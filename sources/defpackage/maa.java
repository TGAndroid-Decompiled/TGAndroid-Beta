package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class maa implements Runnable {
    public final byte a;
    public final jca b;

    public maa(jca jcaVar, byte b) {
        this.a = b;
        this.b = jcaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jca jcaVar = this.b;
        switch (b) {
            case 0:
                jcaVar.getClass();
                HashSet hashSet = op5.a;
                gz2 gz2Var = fu5.z().p;
                if (((CountDownLatch) gz2Var.c) == null) {
                    gz2Var.c = new CountDownLatch(1);
                }
                op5.b = true;
                op5.e = false;
                op5.g = false;
                bm.h3(new maa(jcaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = jcaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = jcaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = jcaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                jcaVar.r0.E(true);
                return;
            case 2:
                jcaVar.W1.start();
                return;
            case 3:
                jcaVar.A(true, true, true);
                return;
            default:
                xw7 e = xw7.e();
                maa maaVar = jcaVar.T1;
                e.e.remove(maaVar);
                xw7.e().d(maaVar);
                return;
        }
    }
}
