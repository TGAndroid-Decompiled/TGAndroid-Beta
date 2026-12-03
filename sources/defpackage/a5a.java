package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class a5a implements Runnable {
    public final byte a;
    public final x6a b;

    public a5a(x6a x6aVar, byte b) {
        this.a = b;
        this.b = x6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                x6aVar.getClass();
                HashSet hashSet = lm5.a;
                py2 py2Var = br5.z().p;
                if (((CountDownLatch) py2Var.c) == null) {
                    py2Var.c = new CountDownLatch(1);
                }
                lm5.b = true;
                lm5.e = false;
                lm5.g = false;
                ol.e3(new a5a(x6aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = x6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = x6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = x6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                x6aVar.r0.E(true);
                return;
            case 2:
                x6aVar.W1.start();
                return;
            case 3:
                x6aVar.B(true, true, true);
                return;
            default:
                ds7 e = ds7.e();
                a5a a5aVar = x6aVar.T1;
                e.e.remove(a5aVar);
                ds7.e().d(a5aVar);
                return;
        }
    }
}
