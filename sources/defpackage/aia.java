package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class aia implements Runnable {
    public final byte a;
    public final xja b;

    public aia(xja xjaVar, byte b) {
        this.a = b;
        this.b = xjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                xjaVar.getClass();
                HashSet hashSet = cv5.a;
                q13 q13Var = wz5.z().p;
                if (((CountDownLatch) q13Var.c) == null) {
                    q13Var.c = new CountDownLatch(1);
                }
                cv5.b = true;
                cv5.e = false;
                cv5.g = false;
                cn.h3(new aia(xjaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = xjaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = xjaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = xjaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                xjaVar.u0.E(true);
                return;
            case 2:
                xjaVar.Z1.start();
                return;
            case 3:
                xjaVar.A(true, true, true);
                return;
            default:
                j38 e = j38.e();
                aia aiaVar = xjaVar.W1;
                e.e.remove(aiaVar);
                j38.e().d(aiaVar);
                return;
        }
    }
}
