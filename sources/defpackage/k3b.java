package defpackage;

import java.util.ArrayList;
public final class k3b implements Runnable {
    public final byte a;
    public final q4b b;
    public final ArrayList c;

    public k3b(q4b q4bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = q4bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        q4b q4bVar = this.b;
        switch (b) {
            case 0:
                s8b s8bVar = q4bVar.D0;
                s8bVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!s8bVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!s8bVar.q(0, arrayList, z)) {
                    q4bVar.m0();
                    q4bVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = q4bVar.w0;
                ArrayList arrayList3 = q4bVar.v0;
                q4bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        s67 s67Var = (s67) arrayList.get(i3);
                        int i4 = q4bVar.t0.get(s67Var.e1(), -1);
                        if (i4 >= 0 && ((n4b) arrayList3.get(i4)).b() == s67Var.e1()) {
                            ((n4b) arrayList3.get(i4)).b = s67Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            n4b n4bVar = (n4b) arrayList3.get(i);
                            if (n4bVar.b == null) {
                                q4bVar.s0 = n4bVar.b();
                            } else {
                                arrayList2.add(n4bVar);
                                i++;
                            }
                        }
                    }
                    q4bVar.r0();
                    q4bVar.T.setItemAnimator(null);
                    q4bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
