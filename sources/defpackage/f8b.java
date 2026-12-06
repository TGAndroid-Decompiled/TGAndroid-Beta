package defpackage;

import java.util.ArrayList;
public final class f8b implements Runnable {
    public final byte a;
    public final l9b b;
    public final ArrayList c;

    public f8b(l9b l9bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = l9bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                odb odbVar = l9bVar.D0;
                odbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!odbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!odbVar.q(0, arrayList, z)) {
                    l9bVar.m0();
                    l9bVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = l9bVar.w0;
                ArrayList arrayList3 = l9bVar.v0;
                l9bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        k97 k97Var = (k97) arrayList.get(i3);
                        int i4 = l9bVar.t0.get(k97Var.f1(), -1);
                        if (i4 >= 0 && ((i9b) arrayList3.get(i4)).b() == k97Var.f1()) {
                            ((i9b) arrayList3.get(i4)).b = k97Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            i9b i9bVar = (i9b) arrayList3.get(i);
                            if (i9bVar.b == null) {
                                l9bVar.s0 = i9bVar.b();
                            } else {
                                arrayList2.add(i9bVar);
                                i++;
                            }
                        }
                    }
                    l9bVar.r0();
                    l9bVar.T.setItemAnimator(null);
                    l9bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
