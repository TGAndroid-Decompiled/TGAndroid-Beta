package defpackage;

import java.util.ArrayList;
public final class mab implements Runnable {
    public final byte a;
    public final sbb b;
    public final ArrayList c;

    public mab(sbb sbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sbbVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        sbb sbbVar = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = sbbVar.D0;
                ufbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!ufbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!ufbVar.q(0, arrayList, z)) {
                    sbbVar.n0();
                    sbbVar.s0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = sbbVar.w0;
                ArrayList arrayList3 = sbbVar.v0;
                sbbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ab7 ab7Var = (ab7) arrayList.get(i3);
                        int i4 = sbbVar.t0.get(ab7Var.f1(), -1);
                        if (i4 >= 0 && ((pbb) arrayList3.get(i4)).b() == ab7Var.f1()) {
                            ((pbb) arrayList3.get(i4)).b = ab7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            pbb pbbVar = (pbb) arrayList3.get(i);
                            if (pbbVar.b == null) {
                                sbbVar.s0 = pbbVar.b();
                            } else {
                                arrayList2.add(pbbVar);
                                i++;
                            }
                        }
                    }
                    sbbVar.s0();
                    sbbVar.T.setItemAnimator(null);
                    sbbVar.C0.e();
                    return;
                }
                return;
        }
    }
}
