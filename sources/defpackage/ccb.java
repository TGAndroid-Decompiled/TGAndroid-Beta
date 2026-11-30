package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ccb implements View.OnClickListener {
    public final byte a;
    public final jcb b;

    public ccb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void onClick(View view) {
        mcb mcbVar;
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = jcbVar.d;
                ej6 ej6Var = jcbVar.b;
                ArrayList arrayList = jcbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ej6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ej6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                jcbVar.a0.D1.clear();
                jcbVar.y.d.a();
                jcbVar.g(true);
                jcbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = jcbVar.d;
                ArrayList arrayList3 = jcbVar.c;
                ocb ocbVar = jcbVar.a0;
                d51 d51Var = jcbVar.w;
                if (!d51Var.R) {
                    int i3 = ocb.X1;
                    int i4 = ocbVar.a;
                    HashMap hashMap3 = ocbVar.o1;
                    ArrayList arrayList4 = ocbVar.n1;
                    HashMap hashMap4 = ocbVar.s1;
                    ArrayList arrayList5 = ocbVar.r1;
                    ce7 s1 = ce7.s1(i4);
                    int i5 = jcbVar.a;
                    if (i5 == 5) {
                        bcb bcbVar = ocbVar.P1;
                        if (bcbVar != null) {
                            bcbVar.a(arrayList3);
                        }
                        ocbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        d51Var.setLoading(true);
                        ConnectionsManager.getInstance(ocbVar.a).sendRequest(tL_editCloseFriends, new tua(jcbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = ocbVar.H1;
                        if (i6 == 3) {
                            mcbVar = new mcb(ocbVar.H1, ocbVar.a, new ArrayList(ocb.N0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = mcbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = mcbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            mcbVar = new mcb(i6, ocbVar.a, ocbVar.q1);
                        } else if (i6 == 4) {
                            mcbVar = new mcb(ocbVar.H1, ocbVar.a, new ArrayList(ocb.N0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = mcbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = mcbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            mcbVar = new mcb(i6, ocbVar.a, (ArrayList) null);
                        }
                        ocbVar.H0(mcbVar, new z78(ocbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (ocbVar.T1) {
                            ocbVar.G0();
                            ocbVar.H0(new mcb(2, ocbVar.a, arrayList3), new z78(ocbVar, (byte) 1), false);
                            return;
                        }
                        ocbVar.G0();
                        ocbVar.l1.F(0);
                        return;
                    } else if (i5 == 3) {
                        if (ocbVar.T1) {
                            HashSet N0 = ocb.N0(arrayList3, hashMap2);
                            if (!N0.isEmpty()) {
                                ocbVar.G0();
                                mcb mcbVar2 = new mcb(3, ocbVar.a, new ArrayList(N0));
                                ArrayList arrayList8 = mcbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = mcbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                ocbVar.H0(mcbVar2, new acb(jcbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!ocb.N0(arrayList3, hashMap2).isEmpty()) {
                            ocbVar.H1 = 3;
                            ocbVar.G0();
                            ocbVar.l1.F(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet N02 = ocb.N0(arrayList3, hashMap2);
                        d51Var.setLoading(true);
                        s8b O1 = ce7.s1(ocbVar.a).O1();
                        acb acbVar = new acb(jcbVar, (byte) 2);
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
                            TLRPC.InputPeer j1 = ce7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new is9(acbVar, (byte) 9));
                        return;
                    } else {
                        ocbVar.H1 = i5;
                        ocbVar.G0();
                        ocbVar.l1.F(0);
                        return;
                    }
                }
                return;
            default:
                ocb ocbVar2 = jcbVar.a0;
                if (ocbVar2.I1) {
                    ocbVar2.G1 = 5;
                    ocbVar2.l1.F(1);
                    return;
                }
                ocb ocbVar3 = new ocb(jcbVar.getContext(), ocbVar2.J0);
                ocbVar3.P1 = new bcb(jcbVar, (byte) 1);
                ocbVar3.K1 = ocbVar2.K1;
                ocbVar3.show();
                return;
        }
    }
}
