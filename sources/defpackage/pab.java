package defpackage;

import java.util.ArrayList;
public final class pab implements Runnable {
    public final byte a;
    public final vbb b;
    public final ArrayList c;

    public pab(vbb vbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vbbVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                xfb xfbVar = vbbVar.D0;
                xfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!xfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!xfbVar.q(0, arrayList, z)) {
                    vbbVar.n0();
                    vbbVar.s0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = vbbVar.w0;
                ArrayList arrayList3 = vbbVar.v0;
                vbbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        db7 db7Var = (db7) arrayList.get(i3);
                        int i4 = vbbVar.t0.get(db7Var.f1(), -1);
                        if (i4 >= 0 && ((sbb) arrayList3.get(i4)).b() == db7Var.f1()) {
                            ((sbb) arrayList3.get(i4)).b = db7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            sbb sbbVar = (sbb) arrayList3.get(i);
                            if (sbbVar.b == null) {
                                vbbVar.s0 = sbbVar.b();
                            } else {
                                arrayList2.add(sbbVar);
                                i++;
                            }
                        }
                    }
                    vbbVar.s0();
                    vbbVar.T.setItemAnimator(null);
                    vbbVar.C0.e();
                    return;
                }
                return;
        }
    }
}
