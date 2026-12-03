package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class b5a implements Runnable {
    public final byte a;
    public final y6a b;

    public b5a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                y6aVar.getClass();
                HashSet hashSet = nm5.a;
                qy2 qy2Var = dr5.z().p;
                if (((CountDownLatch) qy2Var.c) == null) {
                    qy2Var.c = new CountDownLatch(1);
                }
                nm5.b = true;
                nm5.e = false;
                nm5.g = false;
                pl.f3(new b5a(y6aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = y6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = y6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = y6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                y6aVar.r0.E(true);
                return;
            case 2:
                y6aVar.W1.start();
                return;
            case 3:
                y6aVar.B(true, true, true);
                return;
            default:
                es7 e = es7.e();
                b5a b5aVar = y6aVar.T1;
                e.e.remove(b5aVar);
                es7.e().d(b5aVar);
                return;
        }
    }
}
