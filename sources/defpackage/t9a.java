package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class t9a implements Runnable {
    public final byte a;
    public final qba b;

    public t9a(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                qbaVar.getClass();
                HashSet hashSet = gp5.a;
                py2 py2Var = zt5.z().p;
                if (((CountDownLatch) py2Var.c) == null) {
                    py2Var.c = new CountDownLatch(1);
                }
                gp5.b = true;
                gp5.e = false;
                gp5.g = false;
                nm.i3(new t9a(qbaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = qbaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = qbaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = qbaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                qbaVar.u0.E(true);
                return;
            case 2:
                qbaVar.Z1.start();
                return;
            case 3:
                qbaVar.A(true, true, true);
                return;
            default:
                ex7 e = ex7.e();
                t9a t9aVar = qbaVar.W1;
                e.e.remove(t9aVar);
                ex7.e().d(t9aVar);
                return;
        }
    }
}
