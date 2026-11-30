package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class idb implements View.OnClickListener {
    public final byte a;
    public final pdb b;

    public idb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override
    public final void onClick(View view) {
        sdb sdbVar;
        byte b = this.a;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = pdbVar.d;
                ik6 ik6Var = pdbVar.b;
                ArrayList arrayList = pdbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ik6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ik6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                pdbVar.a0.D1.clear();
                pdbVar.y.d.a();
                pdbVar.g(true);
                pdbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = pdbVar.d;
                ArrayList arrayList3 = pdbVar.c;
                udb udbVar = pdbVar.a0;
                d51 d51Var = pdbVar.w;
                if (!d51Var.R) {
                    int i3 = udb.X1;
                    int i4 = udbVar.a;
                    HashMap hashMap3 = udbVar.o1;
                    ArrayList arrayList4 = udbVar.n1;
                    HashMap hashMap4 = udbVar.s1;
                    ArrayList arrayList5 = udbVar.r1;
                    ef7 s1 = ef7.s1(i4);
                    int i5 = pdbVar.a;
                    if (i5 == 5) {
                        hdb hdbVar = udbVar.P1;
                        if (hdbVar != null) {
                            hdbVar.a(arrayList3);
                        }
                        udbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        d51Var.setLoading(true);
                        ConnectionsManager.getInstance(udbVar.a).sendRequest(tL_editCloseFriends, new bwa(pdbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = udbVar.H1;
                        if (i6 == 3) {
                            sdbVar = new sdb(udbVar.H1, udbVar.a, new ArrayList(udb.N0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = sdbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = sdbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            sdbVar = new sdb(i6, udbVar.a, udbVar.q1);
                        } else if (i6 == 4) {
                            sdbVar = new sdb(udbVar.H1, udbVar.a, new ArrayList(udb.N0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = sdbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = sdbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            sdbVar = new sdb(i6, udbVar.a, (ArrayList) null);
                        }
                        udbVar.H0(sdbVar, new g98(udbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (udbVar.T1) {
                            udbVar.G0();
                            udbVar.H0(new sdb(2, udbVar.a, arrayList3), new g98(udbVar, (byte) 1), false);
                            return;
                        }
                        udbVar.G0();
                        udbVar.l1.F(0);
                        return;
                    } else if (i5 == 3) {
                        if (udbVar.T1) {
                            HashSet N0 = udb.N0(arrayList3, hashMap2);
                            if (!N0.isEmpty()) {
                                udbVar.G0();
                                sdb sdbVar2 = new sdb(3, udbVar.a, new ArrayList(N0));
                                ArrayList arrayList8 = sdbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = sdbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                udbVar.H0(sdbVar2, new gdb(pdbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!udb.N0(arrayList3, hashMap2).isEmpty()) {
                            udbVar.H1 = 3;
                            udbVar.G0();
                            udbVar.l1.F(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet N02 = udb.N0(arrayList3, hashMap2);
                        d51Var.setLoading(true);
                        z9b O1 = ef7.s1(udbVar.a).O1();
                        gdb gdbVar = new gdb(pdbVar, (byte) 2);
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
                        Iterator it = N02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer j1 = ef7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new pt9(gdbVar, (byte) 9));
                        return;
                    } else {
                        udbVar.H1 = i5;
                        udbVar.G0();
                        udbVar.l1.F(0);
                        return;
                    }
                }
                return;
            default:
                udb udbVar2 = pdbVar.a0;
                if (udbVar2.I1) {
                    udbVar2.G1 = 5;
                    udbVar2.l1.F(1);
                    return;
                }
                udb udbVar3 = new udb(pdbVar.getContext(), udbVar2.J0);
                udbVar3.P1 = new hdb(pdbVar, (byte) 1);
                udbVar3.K1 = udbVar2.K1;
                udbVar3.show();
                return;
        }
    }
}
