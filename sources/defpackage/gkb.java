package defpackage;

import java.util.ArrayList;
public final class gkb implements Runnable {
    public final byte a;
    public final llb b;
    public final ArrayList c;

    public gkb(llb llbVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = llbVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        llb llbVar = this.b;
        switch (b) {
            case 0:
                mpb mpbVar = llbVar.G0;
                mpbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!mpbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!mpbVar.q(0, arrayList, z)) {
                    llbVar.t0();
                    llbVar.z0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = llbVar.z0;
                ArrayList arrayList3 = llbVar.y0;
                llbVar.D0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        fi7 fi7Var = (fi7) arrayList.get(i3);
                        int i4 = llbVar.w0.get(fi7Var.i1(), -1);
                        if (i4 >= 0 && ((jlb) arrayList3.get(i4)).b() == fi7Var.i1()) {
                            ((jlb) arrayList3.get(i4)).b = fi7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            jlb jlbVar = (jlb) arrayList3.get(i);
                            if (jlbVar.b == null) {
                                llbVar.v0 = jlbVar.b();
                            } else {
                                arrayList2.add(jlbVar);
                                i++;
                            }
                        }
                    }
                    llbVar.z0();
                    llbVar.W.setItemAnimator(null);
                    llbVar.F0.e();
                    return;
                }
                return;
        }
    }
}
