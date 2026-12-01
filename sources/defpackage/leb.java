package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class leb implements View.OnClickListener {
    public final byte a;
    public final teb b;

    public leb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void onClick(View view) {
        web webVar;
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = tebVar.d;
                gl6 gl6Var = tebVar.b;
                ArrayList arrayList = tebVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gl6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        gl6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                tebVar.a0.z1.clear();
                tebVar.y.d.a();
                tebVar.g(true);
                tebVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = tebVar.d;
                ArrayList arrayList3 = tebVar.c;
                yeb yebVar = tebVar.a0;
                o51 o51Var = tebVar.w;
                if (!o51Var.R) {
                    int i3 = yeb.T1;
                    int i4 = yebVar.a;
                    HashMap hashMap3 = yebVar.k1;
                    ArrayList arrayList4 = yebVar.j1;
                    HashMap hashMap4 = yebVar.o1;
                    ArrayList arrayList5 = yebVar.n1;
                    fg7 s1 = fg7.s1(i4);
                    int i5 = tebVar.a;
                    if (i5 == 5) {
                        keb kebVar = yebVar.L1;
                        if (kebVar != null) {
                            kebVar.a(arrayList3);
                        }
                        yebVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o51Var.setLoading(true);
                        ConnectionsManager.getInstance(yebVar.a).sendRequest(tL_editCloseFriends, new fxa(tebVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = yebVar.D1;
                        if (i6 == 3) {
                            webVar = new web(yebVar.D1, yebVar.a, new ArrayList(yeb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = webVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = webVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            webVar = new web(i6, yebVar.a, yebVar.m1);
                        } else if (i6 == 4) {
                            webVar = new web(yebVar.D1, yebVar.a, new ArrayList(yeb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = webVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = webVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            webVar = new web(i6, yebVar.a, (ArrayList) null);
                        }
                        yebVar.B0(webVar, new ja8(yebVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (yebVar.P1) {
                            yebVar.A0();
                            yebVar.B0(new web(2, yebVar.a, arrayList3), new ja8(yebVar, (byte) 1), false);
                            return;
                        }
                        yebVar.A0();
                        yebVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (yebVar.P1) {
                            HashSet H0 = yeb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                yebVar.A0();
                                web webVar2 = new web(3, yebVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = webVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = webVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                yebVar.B0(webVar2, new jeb(tebVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!yeb.H0(arrayList3, hashMap2).isEmpty()) {
                            yebVar.D1 = 3;
                            yebVar.A0();
                            yebVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = yeb.H0(arrayList3, hashMap2);
                        o51Var.setLoading(true);
                        dbb O1 = fg7.s1(yebVar.a).O1();
                        jeb jebVar = new jeb(tebVar, (byte) 2);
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
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new ru9(jebVar, (byte) 9));
                        return;
                    } else {
                        yebVar.D1 = i5;
                        yebVar.A0();
                        yebVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                yeb yebVar2 = tebVar.a0;
                if (yebVar2.E1) {
                    yebVar2.C1 = 5;
                    yebVar2.h1.E(1);
                    return;
                }
                yeb yebVar3 = new yeb(tebVar.getContext(), yebVar2.H0);
                yebVar3.L1 = new keb(tebVar, (byte) 1);
                yebVar3.G1 = yebVar2.G1;
                yebVar3.show();
                return;
        }
    }
}
