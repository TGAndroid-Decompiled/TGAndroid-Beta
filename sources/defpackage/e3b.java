package defpackage;

import java.util.ArrayList;
public final class e3b implements Runnable {
    public final byte a;
    public final k4b b;
    public final ArrayList c;

    public e3b(k4b k4bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = k4bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        k4b k4bVar = this.b;
        switch (b) {
            case 0:
                l8b l8bVar = k4bVar.D0;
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
                    k4bVar.k0();
                    k4bVar.p0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = k4bVar.w0;
                ArrayList arrayList3 = k4bVar.v0;
                k4bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        y57 y57Var = (y57) arrayList.get(i3);
                        int i4 = k4bVar.t0.get(y57Var.e1(), -1);
                        if (i4 >= 0 && ((h4b) arrayList3.get(i4)).b() == y57Var.e1()) {
                            ((h4b) arrayList3.get(i4)).b = y57Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            h4b h4bVar = (h4b) arrayList3.get(i);
                            if (h4bVar.b == null) {
                                k4bVar.s0 = h4bVar.b();
                            } else {
                                arrayList2.add(h4bVar);
                                i++;
                            }
                        }
                    }
                    k4bVar.p0();
                    k4bVar.T.setItemAnimator(null);
                    k4bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
