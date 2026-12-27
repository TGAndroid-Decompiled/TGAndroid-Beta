package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class dtb implements View.OnClickListener {
    public final byte a;
    public final ktb b;

    public dtb(ktb ktbVar, byte b) {
        this.a = b;
        this.b = ktbVar;
    }

    @Override
    public final void onClick(View view) {
        ntb ntbVar;
        byte b = this.a;
        ktb ktbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = ktbVar.d;
                fv6 fv6Var = ktbVar.b;
                ArrayList arrayList = ktbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fv6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        fv6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                ktbVar.d0.C1.clear();
                ktbVar.y.d.a();
                ktbVar.g(true);
                ktbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = ktbVar.d;
                ArrayList arrayList3 = ktbVar.c;
                ptb ptbVar = ktbVar.d0;
                z71 z71Var = ktbVar.w;
                if (!z71Var.U) {
                    int i3 = ptb.W1;
                    int i4 = ptbVar.a;
                    HashMap hashMap3 = ptbVar.n1;
                    ArrayList arrayList4 = ptbVar.m1;
                    HashMap hashMap4 = ptbVar.r1;
                    ArrayList arrayList5 = ptbVar.q1;
                    kq7 w1 = kq7.w1(i4);
                    int i5 = ktbVar.a;
                    if (i5 == 5) {
                        ctb ctbVar = ptbVar.O1;
                        if (ctbVar != null) {
                            ctbVar.a(arrayList3);
                        }
                        ptbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.id = new ArrayList<>();
                        tLMethod.id.addAll(arrayList3);
                        z71Var.setLoading(true);
                        ConnectionsManager.getInstance(ptbVar.a).sendRequest(tLMethod, new x3b(ktbVar, w1, (byte) 15));
                        return;
                    } else if (i5 == 0) {
                        int i6 = ptbVar.G1;
                        if (i6 == 3) {
                            ntbVar = new ntb(ptbVar.G1, ptbVar.a, new ArrayList(ptb.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = ntbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = ntbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            ntbVar = new ntb(i6, ptbVar.a, ptbVar.p1);
                        } else if (i6 == 4) {
                            ntbVar = new ntb(ptbVar.G1, ptbVar.a, new ArrayList(ptb.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = ntbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = ntbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            ntbVar = new ntb(i6, ptbVar.a, (ArrayList) null);
                        }
                        ptbVar.C0(ntbVar, new tm8(ptbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (ptbVar.S1) {
                            ptbVar.B0();
                            ptbVar.C0(new ntb(2, ptbVar.a, arrayList3), new tm8(ptbVar, (byte) 1), false);
                            return;
                        }
                        ptbVar.B0();
                        ptbVar.k1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (ptbVar.S1) {
                            HashSet I0 = ptb.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                ptbVar.B0();
                                ntb ntbVar2 = new ntb(3, ptbVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = ntbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = ntbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                ptbVar.C0(ntbVar2, new btb(ktbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!ptb.I0(arrayList3, hashMap2).isEmpty()) {
                            ptbVar.G1 = 3;
                            ptbVar.B0();
                            ptbVar.k1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = ptb.I0(arrayList3, hashMap2);
                        z71Var.setLoading(true);
                        npb S1 = kq7.w1(ptbVar.a).S1();
                        btb btbVar = new btb(ktbVar, (byte) 2);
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
                            TLRPC.InputPeer n1 = kq7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tLMethod2.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        tLMethod2.limit = Math.max(tLMethod2.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod2, new sja(btbVar, (byte) 8));
                        return;
                    } else {
                        ptbVar.G1 = i5;
                        ptbVar.B0();
                        ptbVar.k1.E(0);
                        return;
                    }
                }
                return;
            default:
                ptb ptbVar2 = ktbVar.d0;
                if (ptbVar2.H1) {
                    ptbVar2.F1 = 5;
                    ptbVar2.k1.E(1);
                    return;
                }
                ptb ptbVar3 = new ptb(ktbVar.getContext(), ptbVar2.K0);
                ptbVar3.O1 = new ctb(ktbVar, (byte) 1);
                ptbVar3.J1 = ptbVar2.J1;
                ptbVar3.show();
                return;
        }
    }
}
