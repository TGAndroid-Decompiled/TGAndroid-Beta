package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class gcb implements View.OnClickListener {
    public final byte a;
    public final ncb b;

    public gcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override
    public final void onClick(View view) {
        rcb rcbVar;
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = ncbVar.d;
                bm6 bm6Var = ncbVar.b;
                ArrayList arrayList = ncbVar.c;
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
                ncbVar.d0.C1.clear();
                ncbVar.y.d.a();
                ncbVar.g(true);
                ncbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = ncbVar.d;
                ArrayList arrayList3 = ncbVar.c;
                tcb tcbVar = ncbVar.d0;
                k61 k61Var = ncbVar.w;
                if (!k61Var.U) {
                    int i3 = tcb.W1;
                    int i4 = tcbVar.a;
                    HashMap hashMap3 = tcbVar.n1;
                    ArrayList arrayList4 = tcbVar.m1;
                    HashMap hashMap4 = tcbVar.r1;
                    ArrayList arrayList5 = tcbVar.q1;
                    gg7 w1 = gg7.w1(i4);
                    int i5 = ncbVar.a;
                    if (i5 == 5) {
                        fcb fcbVar = tcbVar.O1;
                        if (fcbVar != null) {
                            fcbVar.a(arrayList3);
                        }
                        tcbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.id = new ArrayList<>();
                        tLMethod.id.addAll(arrayList3);
                        k61Var.setLoading(true);
                        ConnectionsManager.getInstance(tcbVar.a).sendRequest(tLMethod, new boa(ncbVar, w1, (byte) 15));
                        return;
                    } else if (i5 == 0) {
                        int i6 = tcbVar.G1;
                        if (i6 == 3) {
                            rcbVar = new rcb(tcbVar.G1, tcbVar.a, new ArrayList(tcb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = rcbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = rcbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            rcbVar = new rcb(i6, tcbVar.a, tcbVar.p1);
                        } else if (i6 == 4) {
                            rcbVar = new rcb(tcbVar.G1, tcbVar.a, new ArrayList(tcb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = rcbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = rcbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            rcbVar = new rcb(i6, tcbVar.a, (ArrayList) null);
                        }
                        tcbVar.B0(rcbVar, new lb8(tcbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (tcbVar.S1) {
                            tcbVar.A0();
                            tcbVar.B0(new rcb(2, tcbVar.a, arrayList3), new lb8(tcbVar, (byte) 1), false);
                            return;
                        }
                        tcbVar.A0();
                        tcbVar.k1.C(0);
                        return;
                    } else if (i5 == 3) {
                        if (tcbVar.S1) {
                            HashSet I0 = tcb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                tcbVar.A0();
                                rcb rcbVar2 = new rcb(3, tcbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = rcbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = rcbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                tcbVar.B0(rcbVar2, new ecb(ncbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!tcb.I0(arrayList3, hashMap2).isEmpty()) {
                            tcbVar.G1 = 3;
                            tcbVar.A0();
                            tcbVar.k1.C(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = tcb.I0(arrayList3, hashMap2);
                        k61Var.setLoading(true);
                        t8b S1 = gg7.w1(tcbVar.a).S1();
                        ecb ecbVar = new ecb(ncbVar, (byte) 2);
                        int i7 = S1.a;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.id = new ArrayList<>();
                        tLMethod2.my_stories_from = true;
                        HashSet hashSet = S1.L;
                        tLMethod2.limit = hashSet.size();
                        int size3 = S1.N - hashSet.size();
                        S1.N = size3;
                        if (size3 < 0) {
                            S1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            h4c n1 = gg7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof p4c)) {
                                hashSet.add(l);
                                tLMethod2.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        tLMethod2.limit = Math.max(tLMethod2.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod2, new oka(ecbVar, (byte) 7));
                        return;
                    } else {
                        tcbVar.G1 = i5;
                        tcbVar.A0();
                        tcbVar.k1.C(0);
                        return;
                    }
                }
                return;
            default:
                tcb tcbVar2 = ncbVar.d0;
                if (tcbVar2.H1) {
                    tcbVar2.F1 = 5;
                    tcbVar2.k1.C(1);
                    return;
                }
                tcb tcbVar3 = new tcb(ncbVar.getContext(), tcbVar2.K0);
                tcbVar3.O1 = new fcb(ncbVar, (byte) 1);
                tcbVar3.J1 = tcbVar2.J1;
                tcbVar3.show();
                return;
        }
    }
}
