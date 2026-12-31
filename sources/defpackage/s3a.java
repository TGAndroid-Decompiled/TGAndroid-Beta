package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class s3a implements Runnable {
    public final byte a;
    public final q5a b;

    public s3a(q5a q5aVar, byte b) {
        this.a = b;
        this.b = q5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q5a q5aVar = this.b;
        switch (b) {
            case 0:
                q5aVar.getClass();
                HashSet hashSet = cm5.a;
                ax2 ax2Var = sq5.z().p;
                if (((CountDownLatch) ax2Var.c) == null) {
                    ax2Var.c = new CountDownLatch(1);
                }
                cm5.b = true;
                cm5.e = false;
                cm5.g = false;
                pm.i3(new s3a(q5aVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = q5aVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = q5aVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = q5aVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                q5aVar.u0.E(true);
                return;
            case 2:
                q5aVar.Z1.start();
                return;
            case 3:
                q5aVar.A(true, true, true);
                return;
            default:
                ws7 e = ws7.e();
                s3a s3aVar = q5aVar.W1;
                e.e.remove(s3aVar);
                ws7.e().d(s3aVar);
                return;
        }
    }
}
