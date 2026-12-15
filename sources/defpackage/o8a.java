package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class o8a implements Runnable {
    public final byte a;
    public final maa b;

    public o8a(maa maaVar, byte b) {
        this.a = b;
        this.b = maaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        maa maaVar = this.b;
        switch (b) {
            case 0:
                maaVar.getClass();
                HashSet hashSet = ap5.a;
                jz2 jz2Var = rt5.z().p;
                if (((CountDownLatch) jz2Var.c) == null) {
                    jz2Var.c = new CountDownLatch(1);
                }
                ap5.b = true;
                ap5.e = false;
                ap5.g = false;
                bm.g3(new o8a(maaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = maaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = maaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = maaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                maaVar.r0.E(true);
                return;
            case 2:
                maaVar.W1.start();
                return;
            case 3:
                maaVar.B(true, true, true);
                return;
            default:
                rv7 e = rv7.e();
                o8a o8aVar = maaVar.T1;
                e.e.remove(o8aVar);
                rv7.e().d(o8aVar);
                return;
        }
    }
}
