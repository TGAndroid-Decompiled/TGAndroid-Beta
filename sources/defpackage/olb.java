package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_editCloseFriends;
import org.telegram.tlgen.TLMethod_contacts_setBlocked;
public final class olb implements View.OnClickListener {
    public final byte a;
    public final vlb b;

    public olb(vlb vlbVar, byte b) {
        this.a = b;
        this.b = vlbVar;
    }

    @Override
    public final void onClick(View view) {
        zlb zlbVar;
        byte b = this.a;
        vlb vlbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = vlbVar.d;
                kp6 kp6Var = vlbVar.b;
                ArrayList arrayList = vlbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kp6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        kp6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                vlbVar.a0.z1.clear();
                vlbVar.y.d.a();
                vlbVar.g(true);
                vlbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = vlbVar.d;
                ArrayList arrayList3 = vlbVar.c;
                bmb bmbVar = vlbVar.a0;
                l61 l61Var = vlbVar.w;
                if (!l61Var.R) {
                    int i3 = bmb.T1;
                    int i4 = bmbVar.a;
                    HashMap hashMap3 = bmbVar.k1;
                    ArrayList arrayList4 = bmbVar.j1;
                    HashMap hashMap4 = bmbVar.o1;
                    ArrayList arrayList5 = bmbVar.n1;
                    pk7 u1 = pk7.u1(i4);
                    int i5 = vlbVar.a;
                    if (i5 == 5) {
                        nlb nlbVar = bmbVar.L1;
                        if (nlbVar != null) {
                            nlbVar.a(arrayList3);
                        }
                        bmbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLMethod_contacts_editCloseFriends tLMethod_contacts_editCloseFriends = new TLMethod_contacts_editCloseFriends();
                        tLMethod_contacts_editCloseFriends.id.addAll(arrayList3);
                        l61Var.setLoading(true);
                        ConnectionsManager.getInstance(bmbVar.a).sendRequest(tLMethod_contacts_editCloseFriends, new nwa(vlbVar, u1, (byte) 15));
                        return;
                    } else if (i5 == 0) {
                        int i6 = bmbVar.D1;
                        if (i6 == 3) {
                            zlbVar = new zlb(bmbVar.D1, bmbVar.a, new ArrayList(bmb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = zlbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = zlbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            zlbVar = new zlb(i6, bmbVar.a, bmbVar.m1);
                        } else if (i6 == 4) {
                            zlbVar = new zlb(bmbVar.D1, bmbVar.a, new ArrayList(bmb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = zlbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = zlbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            zlbVar = new zlb(i6, bmbVar.a, (ArrayList) null);
                        }
                        bmbVar.C0(zlbVar, new jg8(bmbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (bmbVar.P1) {
                            bmbVar.B0();
                            bmbVar.C0(new zlb(2, bmbVar.a, arrayList3), new jg8(bmbVar, (byte) 1), false);
                            return;
                        }
                        bmbVar.B0();
                        bmbVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (bmbVar.P1) {
                            HashSet I0 = bmb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                bmbVar.B0();
                                zlb zlbVar2 = new zlb(3, bmbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = zlbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = zlbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                bmbVar.C0(zlbVar2, new mlb(vlbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!bmb.I0(arrayList3, hashMap2).isEmpty()) {
                            bmbVar.D1 = 3;
                            bmbVar.B0();
                            bmbVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = bmb.I0(arrayList3, hashMap2);
                        l61Var.setLoading(true);
                        yhb Q1 = pk7.u1(bmbVar.a).Q1();
                        mlb mlbVar = new mlb(vlbVar, (byte) 2);
                        int i7 = Q1.a;
                        TLMethod_contacts_setBlocked tLMethod_contacts_setBlocked = new TLMethod_contacts_setBlocked();
                        tLMethod_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = Q1.L;
                        tLMethod_contacts_setBlocked.limit = hashSet.size();
                        int size3 = Q1.N - hashSet.size();
                        Q1.N = size3;
                        if (size3 < 0) {
                            Q1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer l1 = pk7.u1(i7).l1(l.longValue());
                            if (!(l1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tLMethod_contacts_setBlocked.id.add(l1);
                            }
                        }
                        Q1.N = hashSet.size() + Q1.N;
                        tLMethod_contacts_setBlocked.limit = Math.max(tLMethod_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_contacts_setBlocked, new mca(mlbVar, (byte) 8));
                        return;
                    } else {
                        bmbVar.D1 = i5;
                        bmbVar.B0();
                        bmbVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                bmb bmbVar2 = vlbVar.a0;
                if (bmbVar2.E1) {
                    bmbVar2.C1 = 5;
                    bmbVar2.h1.E(1);
                    return;
                }
                bmb bmbVar3 = new bmb(vlbVar.getContext(), bmbVar2.H0);
                bmbVar3.L1 = new nlb(vlbVar, (byte) 1);
                bmbVar3.G1 = bmbVar2.G1;
                bmbVar3.show();
                return;
        }
    }
}
