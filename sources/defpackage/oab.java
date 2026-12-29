package defpackage;

import java.util.ArrayList;
public final class oab implements Runnable {
    public final byte a;
    public final sbb b;
    public final ArrayList c;

    public oab(sbb sbbVar, ArrayList arrayList, byte b) {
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
                pfb pfbVar = sbbVar.G0;
                pfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!pfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!pfbVar.q(0, arrayList, z)) {
                    sbbVar.u0();
                    sbbVar.z0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = sbbVar.z0;
                ArrayList arrayList3 = sbbVar.y0;
                sbbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        dc7 dc7Var = (dc7) arrayList.get(i3);
                        int i4 = sbbVar.w0.get(dc7Var.j1(), -1);
                        if (i4 >= 0 && ((qbb) arrayList3.get(i4)).b() == dc7Var.j1()) {
                            ((qbb) arrayList3.get(i4)).b = dc7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            qbb qbbVar = (qbb) arrayList3.get(i);
                            if (qbbVar.b == null) {
                                sbbVar.v0 = qbbVar.b();
                            } else {
                                arrayList2.add(qbbVar);
                                i++;
                            }
                        }
                    }
                    sbbVar.z0();
                    sbbVar.W.setItemAnimator(null);
                    sbbVar.F0.e();
                    return;
                }
                return;
        }
    }
}
