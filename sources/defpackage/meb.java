package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class meb implements View.OnClickListener {
    public final byte a;
    public final ueb b;

    public meb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void onClick(View view) {
        xeb xebVar;
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = uebVar.d;
                fl6 fl6Var = uebVar.b;
                ArrayList arrayList = uebVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fl6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        fl6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                uebVar.a0.z1.clear();
                uebVar.y.d.a();
                uebVar.g(true);
                uebVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = uebVar.d;
                ArrayList arrayList3 = uebVar.c;
                zeb zebVar = uebVar.a0;
                o51 o51Var = uebVar.w;
                if (!o51Var.R) {
                    int i3 = zeb.T1;
                    int i4 = zebVar.a;
                    HashMap hashMap3 = zebVar.k1;
                    ArrayList arrayList4 = zebVar.j1;
                    HashMap hashMap4 = zebVar.o1;
                    ArrayList arrayList5 = zebVar.n1;
                    fg7 s1 = fg7.s1(i4);
                    int i5 = uebVar.a;
                    if (i5 == 5) {
                        leb lebVar = zebVar.L1;
                        if (lebVar != null) {
                            lebVar.a(arrayList3);
                        }
                        zebVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o51Var.setLoading(true);
                        ConnectionsManager.getInstance(zebVar.a).sendRequest(tL_editCloseFriends, new gxa(uebVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = zebVar.D1;
                        if (i6 == 3) {
                            xebVar = new xeb(zebVar.D1, zebVar.a, new ArrayList(zeb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = xebVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = xebVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            xebVar = new xeb(i6, zebVar.a, zebVar.m1);
                        } else if (i6 == 4) {
                            xebVar = new xeb(zebVar.D1, zebVar.a, new ArrayList(zeb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = xebVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = xebVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            xebVar = new xeb(i6, zebVar.a, (ArrayList) null);
                        }
                        zebVar.B0(xebVar, new ka8(zebVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (zebVar.P1) {
                            zebVar.A0();
                            zebVar.B0(new xeb(2, zebVar.a, arrayList3), new ka8(zebVar, (byte) 1), false);
                            return;
                        }
                        zebVar.A0();
                        zebVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (zebVar.P1) {
                            HashSet H0 = zeb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                zebVar.A0();
                                xeb xebVar2 = new xeb(3, zebVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = xebVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = xebVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                zebVar.B0(xebVar2, new keb(uebVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!zeb.H0(arrayList3, hashMap2).isEmpty()) {
                            zebVar.D1 = 3;
                            zebVar.A0();
                            zebVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = zeb.H0(arrayList3, hashMap2);
                        o51Var.setLoading(true);
                        ebb O1 = fg7.s1(zebVar.a).O1();
                        keb kebVar = new keb(uebVar, (byte) 2);
                        int i7 = O1.a;
                        TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                        tL_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = O1.L;
                        tL_contacts_setBlocked.limit = hashSet.size();
                        int size3 = O1.N - hashSet.size();
                        O1.N = size3;
                        if (size3 < 0) {
                            O1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = H02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer j1 = fg7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new su9(kebVar, (byte) 9));
                        return;
                    } else {
                        zebVar.D1 = i5;
                        zebVar.A0();
                        zebVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                zeb zebVar2 = uebVar.a0;
                if (zebVar2.E1) {
                    zebVar2.C1 = 5;
                    zebVar2.h1.E(1);
                    return;
                }
                zeb zebVar3 = new zeb(uebVar.getContext(), zebVar2.H0);
                zebVar3.L1 = new leb(uebVar, (byte) 1);
                zebVar3.G1 = zebVar2.G1;
                zebVar3.show();
                return;
        }
    }
}
