package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class tha implements Runnable {
    public final byte a;
    public final pja b;

    public tha(pja pjaVar, byte b) {
        this.a = b;
        this.b = pjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pja pjaVar = this.b;
        switch (b) {
            case 0:
                pjaVar.getClass();
                HashSet hashSet = tu5.a;
                i13 i13Var = nz5.z().p;
                if (((CountDownLatch) i13Var.c) == null) {
                    i13Var.c = new CountDownLatch(1);
                }
                tu5.b = true;
                tu5.e = false;
                tu5.g = false;
                an.i3(new tha(pjaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = pjaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = pjaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = pjaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                pjaVar.u0.E(true);
                return;
            case 2:
                pjaVar.Z1.start();
                return;
            case 3:
                pjaVar.A(true, true, true);
                return;
            default:
                e38 e = e38.e();
                tha thaVar = pjaVar.W1;
                e.e.remove(thaVar);
                e38.e().d(thaVar);
                return;
        }
    }
}
