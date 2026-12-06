package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class t6a implements Runnable {
    public final byte a;
    public final r8a b;

    public t6a(r8a r8aVar, byte b) {
        this.a = b;
        this.b = r8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                r8aVar.getClass();
                HashSet hashSet = an5.a;
                uy2 uy2Var = rr5.z().p;
                if (((CountDownLatch) uy2Var.c) == null) {
                    uy2Var.c = new CountDownLatch(1);
                }
                an5.b = true;
                an5.e = false;
                an5.g = false;
                ul.f3(new t6a(r8aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = r8aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = r8aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = r8aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                r8aVar.r0.E(true);
                return;
            case 2:
                r8aVar.W1.start();
                return;
            case 3:
                r8aVar.B(true, true, true);
                return;
            default:
                yt7 e = yt7.e();
                t6a t6aVar = r8aVar.T1;
                e.e.remove(t6aVar);
                yt7.e().d(t6aVar);
                return;
        }
    }
}
