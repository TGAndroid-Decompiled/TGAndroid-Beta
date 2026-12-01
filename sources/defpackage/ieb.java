package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ieb implements View.OnClickListener {
    public final byte a;
    public final qeb b;

    public ieb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void onClick(View view) {
        teb tebVar;
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = qebVar.d;
                fl6 fl6Var = qebVar.b;
                ArrayList arrayList = qebVar.c;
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
                qebVar.a0.z1.clear();
                qebVar.y.d.a();
                qebVar.g(true);
                qebVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = qebVar.d;
                ArrayList arrayList3 = qebVar.c;
                veb vebVar = qebVar.a0;
                o51 o51Var = qebVar.w;
                if (!o51Var.R) {
                    int i3 = veb.T1;
                    int i4 = vebVar.a;
                    HashMap hashMap3 = vebVar.k1;
                    ArrayList arrayList4 = vebVar.j1;
                    HashMap hashMap4 = vebVar.o1;
                    ArrayList arrayList5 = vebVar.n1;
                    fg7 s1 = fg7.s1(i4);
                    int i5 = qebVar.a;
                    if (i5 == 5) {
                        heb hebVar = vebVar.L1;
                        if (hebVar != null) {
                            hebVar.a(arrayList3);
                        }
                        vebVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o51Var.setLoading(true);
                        ConnectionsManager.getInstance(vebVar.a).sendRequest(tL_editCloseFriends, new cxa(qebVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = vebVar.D1;
                        if (i6 == 3) {
                            tebVar = new teb(vebVar.D1, vebVar.a, new ArrayList(veb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = tebVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = tebVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            tebVar = new teb(i6, vebVar.a, vebVar.m1);
                        } else if (i6 == 4) {
                            tebVar = new teb(vebVar.D1, vebVar.a, new ArrayList(veb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = tebVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = tebVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            tebVar = new teb(i6, vebVar.a, (ArrayList) null);
                        }
                        vebVar.B0(tebVar, new ga8(vebVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (vebVar.P1) {
                            vebVar.A0();
                            vebVar.B0(new teb(2, vebVar.a, arrayList3), new ga8(vebVar, (byte) 1), false);
                            return;
                        }
                        vebVar.A0();
                        vebVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (vebVar.P1) {
                            HashSet H0 = veb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                vebVar.A0();
                                teb tebVar2 = new teb(3, vebVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = tebVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = tebVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                vebVar.B0(tebVar2, new geb(qebVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!veb.H0(arrayList3, hashMap2).isEmpty()) {
                            vebVar.D1 = 3;
                            vebVar.A0();
                            vebVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = veb.H0(arrayList3, hashMap2);
                        o51Var.setLoading(true);
                        abb O1 = fg7.s1(vebVar.a).O1();
                        geb gebVar = new geb(qebVar, (byte) 2);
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
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new ou9(gebVar, (byte) 9));
                        return;
                    } else {
                        vebVar.D1 = i5;
                        vebVar.A0();
                        vebVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                veb vebVar2 = qebVar.a0;
                if (vebVar2.E1) {
                    vebVar2.C1 = 5;
                    vebVar2.h1.E(1);
                    return;
                }
                veb vebVar3 = new veb(qebVar.getContext(), vebVar2.H0);
                vebVar3.L1 = new heb(qebVar, (byte) 1);
                vebVar3.G1 = vebVar2.G1;
                vebVar3.show();
                return;
        }
    }
}
