package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class h4a implements Runnable {
    public final byte a;
    public final e6a b;

    public h4a(e6a e6aVar, byte b) {
        this.a = b;
        this.b = e6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e6a e6aVar = this.b;
        switch (b) {
            case 0:
                e6aVar.getClass();
                HashSet hashSet = rl5.a;
                wx2 wx2Var = hq5.z().p;
                if (((CountDownLatch) wx2Var.c) == null) {
                    wx2Var.c = new CountDownLatch(1);
                }
                rl5.b = true;
                rl5.e = false;
                rl5.g = false;
                gl.e3(new h4a(e6aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = e6aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = e6aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = e6aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                e6aVar.r0.E(true);
                return;
            case 2:
                e6aVar.W1.start();
                return;
            case 3:
                e6aVar.B(true, true, true);
                return;
            default:
                kr7 e = kr7.e();
                h4a h4aVar = e6aVar.T1;
                e.e.remove(h4aVar);
                kr7.e().d(h4aVar);
                return;
        }
    }
}
