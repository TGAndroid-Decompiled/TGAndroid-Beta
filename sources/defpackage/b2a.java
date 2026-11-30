package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class b2a implements Runnable {
    public final byte a;
    public final y3a b;

    public b2a(y3a y3aVar, byte b) {
        this.a = b;
        this.b = y3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y3a y3aVar = this.b;
        switch (b) {
            case 0:
                y3aVar.getClass();
                HashSet hashSet = qj5.a;
                bx2 bx2Var = ho5.z().p;
                if (((CountDownLatch) bx2Var.c) == null) {
                    bx2Var.c = new CountDownLatch(1);
                }
                qj5.b = true;
                qj5.e = false;
                qj5.g = false;
                gl.e3(new b2a(y3aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = y3aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = y3aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = y3aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                y3aVar.r0.E(true);
                return;
            case 2:
                y3aVar.W1.start();
                return;
            case 3:
                y3aVar.B(true, true, true);
                return;
            default:
                ep7 e = ep7.e();
                b2a b2aVar = y3aVar.T1;
                e.e.remove(b2aVar);
                ep7.e().d(b2aVar);
                return;
        }
    }
}
