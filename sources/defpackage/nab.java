package defpackage;

import java.util.ArrayList;
public final class nab implements Runnable {
    public final byte a;
    public final tbb b;
    public final ArrayList c;

    public nab(tbb tbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = tbbVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        tbb tbbVar = this.b;
        switch (b) {
            case 0:
                vfb vfbVar = tbbVar.D0;
                vfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!vfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!vfbVar.q(0, arrayList, z)) {
                    tbbVar.n0();
                    tbbVar.s0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = tbbVar.w0;
                ArrayList arrayList3 = tbbVar.v0;
                tbbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        bb7 bb7Var = (bb7) arrayList.get(i3);
                        int i4 = tbbVar.t0.get(bb7Var.f1(), -1);
                        if (i4 >= 0 && ((qbb) arrayList3.get(i4)).b() == bb7Var.f1()) {
                            ((qbb) arrayList3.get(i4)).b = bb7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            qbb qbbVar = (qbb) arrayList3.get(i);
                            if (qbbVar.b == null) {
                                tbbVar.s0 = qbbVar.b();
                            } else {
                                arrayList2.add(qbbVar);
                                i++;
                            }
                        }
                    }
                    tbbVar.s0();
                    tbbVar.T.setItemAnimator(null);
                    tbbVar.C0.e();
                    return;
                }
                return;
        }
    }
}
