package defpackage;

import java.util.ArrayList;
public final class v8b implements Runnable {
    public final byte a;
    public final z9b b;
    public final ArrayList c;

    public v8b(z9b z9bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = z9bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                wdb wdbVar = z9bVar.G0;
                wdbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!wdbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!wdbVar.q(0, arrayList, z)) {
                    z9bVar.u0();
                    z9bVar.z0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = z9bVar.z0;
                ArrayList arrayList3 = z9bVar.y0;
                z9bVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        xa7 xa7Var = (xa7) arrayList.get(i3);
                        int i4 = z9bVar.w0.get(xa7Var.j1(), -1);
                        if (i4 >= 0 && ((x9b) arrayList3.get(i4)).b() == xa7Var.j1()) {
                            ((x9b) arrayList3.get(i4)).b = xa7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            x9b x9bVar = (x9b) arrayList3.get(i);
                            if (x9bVar.b == null) {
                                z9bVar.v0 = x9bVar.b();
                            } else {
                                arrayList2.add(x9bVar);
                                i++;
                            }
                        }
                    }
                    z9bVar.z0();
                    z9bVar.W.setItemAnimator(null);
                    z9bVar.F0.e();
                    return;
                }
                return;
        }
    }
}
