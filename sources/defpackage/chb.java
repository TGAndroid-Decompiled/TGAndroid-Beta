package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class chb implements View.OnClickListener {
    public final byte a;
    public final jhb b;

    public chb(jhb jhbVar, byte b) {
        this.a = b;
        this.b = jhbVar;
    }

    @Override
    public final void onClick(View view) {
        mhb mhbVar;
        byte b = this.a;
        jhb jhbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = jhbVar.d;
                qm6 qm6Var = jhbVar.b;
                ArrayList arrayList = jhbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qm6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        qm6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                jhbVar.a0.z1.clear();
                jhbVar.y.d.a();
                jhbVar.g(true);
                jhbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = jhbVar.d;
                ArrayList arrayList3 = jhbVar.c;
                ohb ohbVar = jhbVar.a0;
                g61 g61Var = jhbVar.w;
                if (!g61Var.R) {
                    int i3 = ohb.T1;
                    int i4 = ohbVar.a;
                    HashMap hashMap3 = ohbVar.k1;
                    ArrayList arrayList4 = ohbVar.j1;
                    HashMap hashMap4 = ohbVar.o1;
                    ArrayList arrayList5 = ohbVar.n1;
                    qh7 s1 = qh7.s1(i4);
                    int i5 = jhbVar.a;
                    if (i5 == 5) {
                        bhb bhbVar = ohbVar.L1;
                        if (bhbVar != null) {
                            bhbVar.a(arrayList3);
                        }
                        ohbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        g61Var.setLoading(true);
                        ConnectionsManager.getInstance(ohbVar.a).sendRequest(tL_editCloseFriends, new xza(jhbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = ohbVar.D1;
                        if (i6 == 3) {
                            mhbVar = new mhb(ohbVar.D1, ohbVar.a, new ArrayList(ohb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = mhbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = mhbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            mhbVar = new mhb(i6, ohbVar.a, ohbVar.m1);
                        } else if (i6 == 4) {
                            mhbVar = new mhb(ohbVar.D1, ohbVar.a, new ArrayList(ohb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = mhbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = mhbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            mhbVar = new mhb(i6, ohbVar.a, (ArrayList) null);
                        }
                        ohbVar.B0(mhbVar, new rc8(ohbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (ohbVar.P1) {
                            ohbVar.A0();
                            ohbVar.B0(new mhb(2, ohbVar.a, arrayList3), new rc8(ohbVar, (byte) 1), false);
                            return;
                        }
                        ohbVar.A0();
                        ohbVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (ohbVar.P1) {
                            HashSet H0 = ohb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                ohbVar.A0();
                                mhb mhbVar2 = new mhb(3, ohbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = mhbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = mhbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                ohbVar.B0(mhbVar2, new ahb(jhbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!ohb.H0(arrayList3, hashMap2).isEmpty()) {
                            ohbVar.D1 = 3;
                            ohbVar.A0();
                            ohbVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = ohb.H0(arrayList3, hashMap2);
                        g61Var.setLoading(true);
                        vdb O1 = qh7.s1(ohbVar.a).O1();
                        ahb ahbVar = new ahb(jhbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = qh7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new yt9(ahbVar, (byte) 10));
                        return;
                    } else {
                        ohbVar.D1 = i5;
                        ohbVar.A0();
                        ohbVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                ohb ohbVar2 = jhbVar.a0;
                if (ohbVar2.E1) {
                    ohbVar2.C1 = 5;
                    ohbVar2.h1.E(1);
                    return;
                }
                ohb ohbVar3 = new ohb(jhbVar.getContext(), ohbVar2.H0);
                ohbVar3.L1 = new bhb(jhbVar, (byte) 1);
                ohbVar3.G1 = ohbVar2.G1;
                ohbVar3.show();
                return;
        }
    }
}
