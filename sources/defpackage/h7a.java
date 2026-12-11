package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class h7a implements Runnable {
    public final byte a;
    public final e9a b;

    public h7a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                e9aVar.getClass();
                HashSet hashSet = do5.a;
                wy2 wy2Var = us5.z().p;
                if (((CountDownLatch) wy2Var.c) == null) {
                    wy2Var.c = new CountDownLatch(1);
                }
                do5.b = true;
                do5.e = false;
                do5.g = false;
                am.g3(new h7a(e9aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = e9aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = e9aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = e9aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                e9aVar.r0.E(true);
                return;
            case 2:
                e9aVar.W1.start();
                return;
            case 3:
                e9aVar.B(true, true, true);
                return;
            default:
                ru7 e = ru7.e();
                h7a h7aVar = e9aVar.T1;
                e.e.remove(h7aVar);
                ru7.e().d(h7aVar);
                return;
        }
    }
}
