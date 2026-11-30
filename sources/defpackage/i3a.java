package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class i3a implements Runnable {
    public final byte a;
    public final f5a b;

    public i3a(f5a f5aVar, byte b) {
        this.a = b;
        this.b = f5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f5a f5aVar = this.b;
        switch (b) {
            case 0:
                f5aVar.getClass();
                HashSet hashSet = uk5.a;
                dx2 dx2Var = lp5.z().p;
                if (((CountDownLatch) dx2Var.c) == null) {
                    dx2Var.c = new CountDownLatch(1);
                }
                uk5.b = true;
                uk5.e = false;
                uk5.g = false;
                hl.e3(new i3a(f5aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = f5aVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = f5aVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = f5aVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                f5aVar.r0.E(true);
                return;
            case 2:
                f5aVar.W1.start();
                return;
            case 3:
                f5aVar.B(true, true, true);
                return;
            default:
                lq7 e = lq7.e();
                i3a i3aVar = f5aVar.T1;
                e.e.remove(i3aVar);
                lq7.e().d(i3aVar);
                return;
        }
    }
}
