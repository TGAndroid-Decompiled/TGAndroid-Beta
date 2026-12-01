package defpackage;

import java.util.ArrayList;
public final class o5b implements Runnable {
    public final byte a;
    public final v6b b;
    public final ArrayList c;

    public o5b(v6b v6bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = v6bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        v6b v6bVar = this.b;
        switch (b) {
            case 0:
                wab wabVar = v6bVar.D0;
                wabVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!wabVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!wabVar.q(0, arrayList, z)) {
                    v6bVar.l0();
                    v6bVar.q0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = v6bVar.w0;
                ArrayList arrayList3 = v6bVar.v0;
                v6bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        a87 a87Var = (a87) arrayList.get(i3);
                        int i4 = v6bVar.t0.get(a87Var.e1(), -1);
                        if (i4 >= 0 && ((s6b) arrayList3.get(i4)).b() == a87Var.e1()) {
                            ((s6b) arrayList3.get(i4)).b = a87Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            s6b s6bVar = (s6b) arrayList3.get(i);
                            if (s6bVar.b == null) {
                                v6bVar.s0 = s6bVar.b();
                            } else {
                                arrayList2.add(s6bVar);
                                i++;
                            }
                        }
                    }
                    v6bVar.q0();
                    v6bVar.T.setItemAnimator(null);
                    v6bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
