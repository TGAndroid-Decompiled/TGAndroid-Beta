package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ljb implements View.OnClickListener {
    public final byte a;
    public final sjb b;

    public ljb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override
    public final void onClick(View view) {
        wjb wjbVar;
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = sjbVar.d;
                to6 to6Var = sjbVar.b;
                ArrayList arrayList = sjbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    to6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        to6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                sjbVar.a0.z1.clear();
                sjbVar.y.d.a();
                sjbVar.g(true);
                sjbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = sjbVar.d;
                ArrayList arrayList3 = sjbVar.c;
                yjb yjbVar = sjbVar.a0;
                o61 o61Var = sjbVar.w;
                if (!o61Var.R) {
                    int i3 = yjb.T1;
                    int i4 = yjbVar.a;
                    HashMap hashMap3 = yjbVar.k1;
                    ArrayList arrayList4 = yjbVar.j1;
                    HashMap hashMap4 = yjbVar.o1;
                    ArrayList arrayList5 = yjbVar.n1;
                    lj7 s1 = lj7.s1(i4);
                    int i5 = sjbVar.a;
                    if (i5 == 5) {
                        kjb kjbVar = yjbVar.L1;
                        if (kjbVar != null) {
                            kjbVar.a(arrayList3);
                        }
                        yjbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        o61Var.setLoading(true);
                        ConnectionsManager.getInstance(yjbVar.a).sendRequest(tL_editCloseFriends, new t2b(sjbVar, s1, (byte) 10));
                        return;
                    } else if (i5 == 0) {
                        int i6 = yjbVar.D1;
                        if (i6 == 3) {
                            wjbVar = new wjb(yjbVar.D1, yjbVar.a, new ArrayList(yjb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = wjbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = wjbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            wjbVar = new wjb(i6, yjbVar.a, yjbVar.m1);
                        } else if (i6 == 4) {
                            wjbVar = new wjb(yjbVar.D1, yjbVar.a, new ArrayList(yjb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = wjbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = wjbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            wjbVar = new wjb(i6, yjbVar.a, (ArrayList) null);
                        }
                        yjbVar.B0(wjbVar, new se8(yjbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (yjbVar.P1) {
                            yjbVar.A0();
                            yjbVar.B0(new wjb(2, yjbVar.a, arrayList3), new se8(yjbVar, (byte) 1), false);
                            return;
                        }
                        yjbVar.A0();
                        yjbVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (yjbVar.P1) {
                            HashSet H0 = yjb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                yjbVar.A0();
                                wjb wjbVar2 = new wjb(3, yjbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = wjbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = wjbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                yjbVar.B0(wjbVar2, new jjb(sjbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!yjb.H0(arrayList3, hashMap2).isEmpty()) {
                            yjbVar.D1 = 3;
                            yjbVar.A0();
                            yjbVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = yjb.H0(arrayList3, hashMap2);
                        o61Var.setLoading(true);
                        bgb O1 = lj7.s1(yjbVar.a).O1();
                        jjb jjbVar = new jjb(sjbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = lj7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new uv9(jjbVar, (byte) 10));
                        return;
                    } else {
                        yjbVar.D1 = i5;
                        yjbVar.A0();
                        yjbVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                yjb yjbVar2 = sjbVar.a0;
                if (yjbVar2.E1) {
                    yjbVar2.C1 = 5;
                    yjbVar2.h1.E(1);
                    return;
                }
                yjb yjbVar3 = new yjb(sjbVar.getContext(), yjbVar2.H0);
                yjbVar3.L1 = new kjb(sjbVar, (byte) 1);
                yjbVar3.G1 = yjbVar2.G1;
                yjbVar3.show();
                return;
        }
    }
}
