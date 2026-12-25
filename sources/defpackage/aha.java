package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class aha implements Runnable {
    public final byte a;
    public final xia b;

    public aha(xia xiaVar, byte b) {
        this.a = b;
        this.b = xiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                xiaVar.getClass();
                HashSet hashSet = yu5.a;
                o13 o13Var = sz5.z().p;
                if (((CountDownLatch) o13Var.c) == null) {
                    o13Var.c = new CountDownLatch(1);
                }
                yu5.b = true;
                yu5.e = false;
                yu5.g = false;
                cn.h3(new aha(xiaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = xiaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = xiaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = xiaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                xiaVar.u0.E(true);
                return;
            case 2:
                xiaVar.Z1.start();
                return;
            case 3:
                xiaVar.A(true, true, true);
                return;
            default:
                v28 e = v28.e();
                aha ahaVar = xiaVar.W1;
                e.e.remove(ahaVar);
                v28.e().d(ahaVar);
                return;
        }
    }
}
