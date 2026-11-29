package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class j2a implements Runnable {
    public final byte a;
    public final g4a b;

    public j2a(g4a g4aVar, byte b) {
        this.a = b;
        this.b = g4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                g4aVar.getClass();
                HashSet hashSet = lk5.a;
                yx2 yx2Var = dp5.z().p;
                if (((CountDownLatch) yx2Var.c) == null) {
                    yx2Var.c = new CountDownLatch(1);
                }
                lk5.b = true;
                lk5.e = false;
                lk5.g = false;
                hm.d3(new j2a(g4aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = g4aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = g4aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = g4aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                g4aVar.r0.E(true);
                return;
            case 2:
                g4aVar.W1.start();
                return;
            case 3:
                g4aVar.B(true, true, true);
                return;
            default:
                op7 e = op7.e();
                j2a j2aVar = g4aVar.T1;
                e.e.remove(j2aVar);
                op7.e().d(j2aVar);
                return;
        }
    }
}
