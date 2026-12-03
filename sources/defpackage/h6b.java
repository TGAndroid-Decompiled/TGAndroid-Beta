package defpackage;

import java.util.ArrayList;
public final class h6b implements Runnable {
    public final byte a;
    public final o7b b;
    public final ArrayList c;

    public h6b(o7b o7bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = o7bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        o7b o7bVar = this.b;
        switch (b) {
            case 0:
                pbb pbbVar = o7bVar.D0;
                pbbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!pbbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!pbbVar.q(0, arrayList, z)) {
                    o7bVar.m0();
                    o7bVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = o7bVar.w0;
                ArrayList arrayList3 = o7bVar.v0;
                o7bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        s87 s87Var = (s87) arrayList.get(i3);
                        int i4 = o7bVar.t0.get(s87Var.e1(), -1);
                        if (i4 >= 0 && ((l7b) arrayList3.get(i4)).b() == s87Var.e1()) {
                            ((l7b) arrayList3.get(i4)).b = s87Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            l7b l7bVar = (l7b) arrayList3.get(i);
                            if (l7bVar.b == null) {
                                o7bVar.s0 = l7bVar.b();
                            } else {
                                arrayList2.add(l7bVar);
                                i++;
                            }
                        }
                    }
                    o7bVar.r0();
                    o7bVar.T.setItemAnimator(null);
                    o7bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
