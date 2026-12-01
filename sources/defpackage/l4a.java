package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class l4a implements Runnable {
    public final byte a;
    public final i6a b;

    public l4a(i6a i6aVar, byte b) {
        this.a = b;
        this.b = i6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i6a i6aVar = this.b;
        switch (b) {
            case 0:
                i6aVar.getClass();
                HashSet hashSet = rl5.a;
                wx2 wx2Var = hq5.z().p;
                if (((CountDownLatch) wx2Var.c) == null) {
                    wx2Var.c = new CountDownLatch(1);
                }
                rl5.b = true;
                rl5.e = false;
                rl5.g = false;
                gl.e3(new l4a(i6aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = i6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = i6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = i6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                i6aVar.r0.E(true);
                return;
            case 2:
                i6aVar.W1.start();
                return;
            case 3:
                i6aVar.B(true, true, true);
                return;
            default:
                or7 e = or7.e();
                l4a l4aVar = i6aVar.T1;
                e.e.remove(l4aVar);
                or7.e().d(l4aVar);
                return;
        }
    }
}
