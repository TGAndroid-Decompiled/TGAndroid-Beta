package defpackage;

import java.util.ArrayList;
public final class r3b implements Runnable {
    public final byte a;
    public final t4b b;
    public final ArrayList c;

    public r3b(t4b t4bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                l8b l8bVar = t4bVar.G0;
                l8bVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!l8bVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!l8bVar.q(0, arrayList, z)) {
                    t4bVar.t0();
                    t4bVar.y0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = t4bVar.z0;
                ArrayList arrayList3 = t4bVar.y0;
                t4bVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        z77 z77Var = (z77) arrayList.get(i3);
                        int i4 = t4bVar.w0.get(z77Var.j1(), -1);
                        if (i4 >= 0 && ((r4b) arrayList3.get(i4)).b() == z77Var.j1()) {
                            ((r4b) arrayList3.get(i4)).b = z77Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            r4b r4bVar = (r4b) arrayList3.get(i);
                            if (r4bVar.b == null) {
                                t4bVar.v0 = r4bVar.b();
                            } else {
                                arrayList2.add(r4bVar);
                                i++;
                            }
                        }
                    }
                    t4bVar.y0();
                    t4bVar.W.setItemAnimator(null);
                    t4bVar.F0.e();
                    return;
                }
                return;
        }
    }
}
