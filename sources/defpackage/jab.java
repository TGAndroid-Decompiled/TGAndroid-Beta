package defpackage;

import java.util.ArrayList;
public final class jab implements Runnable {
    public final byte a;
    public final pbb b;
    public final ArrayList c;

    public jab(pbb pbbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pbbVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                rfb rfbVar = pbbVar.D0;
                rfbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!rfbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!rfbVar.q(0, arrayList, z)) {
                    pbbVar.n0();
                    pbbVar.s0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = pbbVar.w0;
                ArrayList arrayList3 = pbbVar.v0;
                pbbVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        xa7 xa7Var = (xa7) arrayList.get(i3);
                        int i4 = pbbVar.t0.get(xa7Var.f1(), -1);
                        if (i4 >= 0 && ((mbb) arrayList3.get(i4)).b() == xa7Var.f1()) {
                            ((mbb) arrayList3.get(i4)).b = xa7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            mbb mbbVar = (mbb) arrayList3.get(i);
                            if (mbbVar.b == null) {
                                pbbVar.s0 = mbbVar.b();
                            } else {
                                arrayList2.add(mbbVar);
                                i++;
                            }
                        }
                    }
                    pbbVar.s0();
                    pbbVar.T.setItemAnimator(null);
                    pbbVar.C0.e();
                    return;
                }
                return;
        }
    }
}
