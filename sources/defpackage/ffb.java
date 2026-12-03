package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ffb implements View.OnClickListener {
    public final byte a;
    public final nfb b;

    public ffb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override
    public final void onClick(View view) {
        qfb qfbVar;
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = nfbVar.d;
                bm6 bm6Var = nfbVar.b;
                ArrayList arrayList = nfbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bm6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        bm6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                nfbVar.a0.z1.clear();
                nfbVar.y.d.a();
                nfbVar.g(true);
                nfbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = nfbVar.d;
                ArrayList arrayList3 = nfbVar.c;
                sfb sfbVar = nfbVar.a0;
                b61 b61Var = nfbVar.w;
                if (!b61Var.R) {
                    int i3 = sfb.T1;
                    int i4 = sfbVar.a;
                    HashMap hashMap3 = sfbVar.k1;
                    ArrayList arrayList4 = sfbVar.j1;
                    HashMap hashMap4 = sfbVar.o1;
                    ArrayList arrayList5 = sfbVar.n1;
                    ah7 s1 = ah7.s1(i4);
                    int i5 = nfbVar.a;
                    if (i5 == 5) {
                        efb efbVar = sfbVar.L1;
                        if (efbVar != null) {
                            efbVar.a(arrayList3);
                        }
                        sfbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        b61Var.setLoading(true);
                        ConnectionsManager.getInstance(sfbVar.a).sendRequest(tL_editCloseFriends, new zxa(nfbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = sfbVar.D1;
                        if (i6 == 3) {
                            qfbVar = new qfb(sfbVar.D1, sfbVar.a, new ArrayList(sfb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = qfbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = qfbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            qfbVar = new qfb(i6, sfbVar.a, sfbVar.m1);
                        } else if (i6 == 4) {
                            qfbVar = new qfb(sfbVar.D1, sfbVar.a, new ArrayList(sfb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = qfbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = qfbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            qfbVar = new qfb(i6, sfbVar.a, (ArrayList) null);
                        }
                        sfbVar.B0(qfbVar, new ab8(sfbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (sfbVar.P1) {
                            sfbVar.A0();
                            sfbVar.B0(new qfb(2, sfbVar.a, arrayList3), new ab8(sfbVar, (byte) 1), false);
                            return;
                        }
                        sfbVar.A0();
                        sfbVar.h1.D(0);
                        return;
                    } else if (i5 == 3) {
                        if (sfbVar.P1) {
                            HashSet H0 = sfb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                sfbVar.A0();
                                qfb qfbVar2 = new qfb(3, sfbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = qfbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = qfbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                sfbVar.B0(qfbVar2, new dfb(nfbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!sfb.H0(arrayList3, hashMap2).isEmpty()) {
                            sfbVar.D1 = 3;
                            sfbVar.A0();
                            sfbVar.h1.D(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = sfb.H0(arrayList3, hashMap2);
                        b61Var.setLoading(true);
                        xbb O1 = ah7.s1(sfbVar.a).O1();
                        dfb dfbVar = new dfb(nfbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = ah7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new iv9(dfbVar, (byte) 9));
                        return;
                    } else {
                        sfbVar.D1 = i5;
                        sfbVar.A0();
                        sfbVar.h1.D(0);
                        return;
                    }
                }
                return;
            default:
                sfb sfbVar2 = nfbVar.a0;
                if (sfbVar2.E1) {
                    sfbVar2.C1 = 5;
                    sfbVar2.h1.D(1);
                    return;
                }
                sfb sfbVar3 = new sfb(nfbVar.getContext(), sfbVar2.H0);
                sfbVar3.L1 = new efb(nfbVar, (byte) 1);
                sfbVar3.G1 = sfbVar2.G1;
                sfbVar3.show();
                return;
        }
    }
}
