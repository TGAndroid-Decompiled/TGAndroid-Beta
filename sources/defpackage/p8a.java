package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class p8a implements Runnable {
    public final byte a;
    public final naa b;

    public p8a(naa naaVar, byte b) {
        this.a = b;
        this.b = naaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        naa naaVar = this.b;
        switch (b) {
            case 0:
                naaVar.getClass();
                HashSet hashSet = bp5.a;
                jz2 jz2Var = st5.z().p;
                if (((CountDownLatch) jz2Var.c) == null) {
                    jz2Var.c = new CountDownLatch(1);
                }
                bp5.b = true;
                bp5.e = false;
                bp5.g = false;
                bm.g3(new p8a(naaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = naaVar.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = naaVar.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = naaVar.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                naaVar.r0.E(true);
                return;
            case 2:
                naaVar.W1.start();
                return;
            case 3:
                naaVar.B(true, true, true);
                return;
            default:
                sv7 e = sv7.e();
                p8a p8aVar = naaVar.T1;
                e.e.remove(p8aVar);
                sv7.e().d(p8aVar);
                return;
        }
    }
}
