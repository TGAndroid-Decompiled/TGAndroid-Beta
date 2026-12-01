package defpackage;

import java.util.ArrayList;
public final class l5b implements Runnable {
    public final byte a;
    public final s6b b;
    public final ArrayList c;

    public l5b(s6b s6bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = s6bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        s6b s6bVar = this.b;
        switch (b) {
            case 0:
                tab tabVar = s6bVar.D0;
                tabVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!tabVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!tabVar.q(0, arrayList, z)) {
                    s6bVar.l0();
                    s6bVar.q0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = s6bVar.w0;
                ArrayList arrayList3 = s6bVar.v0;
                s6bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        z77 z77Var = (z77) arrayList.get(i3);
                        int i4 = s6bVar.t0.get(z77Var.e1(), -1);
                        if (i4 >= 0 && ((p6b) arrayList3.get(i4)).b() == z77Var.e1()) {
                            ((p6b) arrayList3.get(i4)).b = z77Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            p6b p6bVar = (p6b) arrayList3.get(i);
                            if (p6bVar.b == null) {
                                s6bVar.s0 = p6bVar.b();
                            } else {
                                arrayList2.add(p6bVar);
                                i++;
                            }
                        }
                    }
                    s6bVar.q0();
                    s6bVar.T.setItemAnimator(null);
                    s6bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
