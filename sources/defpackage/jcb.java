package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class jcb implements View.OnClickListener {
    public final byte a;
    public final rcb b;

    public jcb(rcb rcbVar, byte b) {
        this.a = b;
        this.b = rcbVar;
    }

    @Override
    public final void onClick(View view) {
        ucb ucbVar;
        byte b = this.a;
        rcb rcbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = rcbVar.d;
                zj6 zj6Var = rcbVar.b;
                ArrayList arrayList = rcbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zj6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        zj6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                rcbVar.a0.D1.clear();
                rcbVar.y.d.a();
                rcbVar.g(true);
                rcbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = rcbVar.d;
                ArrayList arrayList3 = rcbVar.c;
                wcb wcbVar = rcbVar.a0;
                c61 c61Var = rcbVar.w;
                if (!c61Var.R) {
                    int i3 = wcb.X1;
                    int i4 = wcbVar.a;
                    HashMap hashMap3 = wcbVar.o1;
                    ArrayList arrayList4 = wcbVar.n1;
                    HashMap hashMap4 = wcbVar.s1;
                    ArrayList arrayList5 = wcbVar.r1;
                    ye7 t1 = ye7.t1(i4);
                    int i5 = rcbVar.a;
                    if (i5 == 5) {
                        icb icbVar = wcbVar.P1;
                        if (icbVar != null) {
                            icbVar.a(arrayList3);
                        }
                        wcbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        c61Var.setLoading(true);
                        ConnectionsManager.getInstance(wcbVar.a).sendRequest(tL_editCloseFriends, new dva(rcbVar, t1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = wcbVar.H1;
                        if (i6 == 3) {
                            ucbVar = new ucb(wcbVar.H1, wcbVar.a, new ArrayList(wcb.N0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = ucbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = ucbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            ucbVar = new ucb(i6, wcbVar.a, wcbVar.q1);
                        } else if (i6 == 4) {
                            ucbVar = new ucb(wcbVar.H1, wcbVar.a, new ArrayList(wcb.N0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = ucbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = ucbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            ucbVar = new ucb(i6, wcbVar.a, (ArrayList) null);
                        }
                        wcbVar.H0(ucbVar, new k88(wcbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (wcbVar.T1) {
                            wcbVar.G0();
                            wcbVar.H0(new ucb(2, wcbVar.a, arrayList3), new k88(wcbVar, (byte) 1), false);
                            return;
                        }
                        wcbVar.G0();
                        wcbVar.l1.F(0);
                        return;
                    } else if (i5 == 3) {
                        if (wcbVar.T1) {
                            HashSet N0 = wcb.N0(arrayList3, hashMap2);
                            if (!N0.isEmpty()) {
                                wcbVar.G0();
                                ucb ucbVar2 = new ucb(3, wcbVar.a, new ArrayList(N0));
                                ArrayList arrayList8 = ucbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = ucbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                wcbVar.H0(ucbVar2, new hcb(rcbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!wcb.N0(arrayList3, hashMap2).isEmpty()) {
                            wcbVar.H1 = 3;
                            wcbVar.G0();
                            wcbVar.l1.F(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet N02 = wcb.N0(arrayList3, hashMap2);
                        c61Var.setLoading(true);
                        z8b P1 = ye7.t1(wcbVar.a).P1();
                        hcb hcbVar = new hcb(rcbVar, (byte) 2);
                        int i7 = P1.a;
                        TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                        tL_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = P1.L;
                        tL_contacts_setBlocked.limit = hashSet.size();
                        int size3 = P1.N - hashSet.size();
                        P1.N = size3;
                        if (size3 < 0) {
                            P1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = N02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer k1 = ye7.t1(i7).k1(l.longValue());
                            if (!(k1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(k1);
                            }
                        }
                        P1.N = hashSet.size() + P1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new qs9(hcbVar, (byte) 9));
                        return;
                    } else {
                        wcbVar.H1 = i5;
                        wcbVar.G0();
                        wcbVar.l1.F(0);
                        return;
                    }
                }
                return;
            default:
                wcb wcbVar2 = rcbVar.a0;
                if (wcbVar2.I1) {
                    wcbVar2.G1 = 5;
                    wcbVar2.l1.F(1);
                    return;
                }
                wcb wcbVar3 = new wcb(rcbVar.getContext(), wcbVar2.J0);
                wcbVar3.P1 = new icb(rcbVar, (byte) 1);
                wcbVar3.K1 = wcbVar2.K1;
                wcbVar3.show();
                return;
        }
    }
}
