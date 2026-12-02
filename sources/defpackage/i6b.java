package defpackage;

import java.util.ArrayList;
public final class i6b implements Runnable {
    public final byte a;
    public final p7b b;
    public final ArrayList c;

    public i6b(p7b p7bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = p7bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                qbb qbbVar = p7bVar.D0;
                qbbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!qbbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!qbbVar.q(0, arrayList, z)) {
                    p7bVar.m0();
                    p7bVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = p7bVar.w0;
                ArrayList arrayList3 = p7bVar.v0;
                p7bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        t87 t87Var = (t87) arrayList.get(i3);
                        int i4 = p7bVar.t0.get(t87Var.e1(), -1);
                        if (i4 >= 0 && ((m7b) arrayList3.get(i4)).b() == t87Var.e1()) {
                            ((m7b) arrayList3.get(i4)).b = t87Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            m7b m7bVar = (m7b) arrayList3.get(i);
                            if (m7bVar.b == null) {
                                p7bVar.s0 = m7bVar.b();
                            } else {
                                arrayList2.add(m7bVar);
                                i++;
                            }
                        }
                    }
                    p7bVar.r0();
                    p7bVar.T.setItemAnimator(null);
                    p7bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
