package defpackage;

import java.util.ArrayList;
public final class b9b implements Runnable {
    public final byte a;
    public final hab b;
    public final ArrayList c;

    public b9b(hab habVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = habVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        hab habVar = this.b;
        switch (b) {
            case 0:
                keb kebVar = habVar.D0;
                kebVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!kebVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!kebVar.q(0, arrayList, z)) {
                    habVar.m0();
                    habVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = habVar.w0;
                ArrayList arrayList3 = habVar.v0;
                habVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        pa7 pa7Var = (pa7) arrayList.get(i3);
                        int i4 = habVar.t0.get(pa7Var.f1(), -1);
                        if (i4 >= 0 && ((eab) arrayList3.get(i4)).b() == pa7Var.f1()) {
                            ((eab) arrayList3.get(i4)).b = pa7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            eab eabVar = (eab) arrayList3.get(i);
                            if (eabVar.b == null) {
                                habVar.s0 = eabVar.b();
                            } else {
                                arrayList2.add(eabVar);
                                i++;
                            }
                        }
                    }
                    habVar.r0();
                    habVar.T.setItemAnimator(null);
                    habVar.C0.e();
                    return;
                }
                return;
        }
    }
}
