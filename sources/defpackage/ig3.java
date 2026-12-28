package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class ig3 implements paf {
    public final byte a;
    public final long b;
    public final Object c;

    public ig3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ng3 ng3Var = (ng3) this.c;
                long j = this.b;
                synchronized (ng3Var) {
                    while (ng3Var.h.d() < ng3Var.h.c && ng3Var.i.f() <= j) {
                        aie aieVar = ng3Var.h;
                        ArrayDeque arrayDeque = aieVar.b;
                        evh.q(!arrayDeque.isEmpty());
                        aieVar.a.add((m55) arrayDeque.remove());
                        ng3Var.i.k();
                        long k = ng3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        ncg.d();
                    }
                    ng3Var.c();
                }
                return;
            case 1:
                wg3 wg3Var = (wg3) this.c;
                long j2 = this.b;
                pm4 pm4Var = wg3Var.k;
                f55 f55Var = wg3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = pm4Var.k;
                pm4Var.h.h();
                if (pm4Var.o == null) {
                    evh.q(!pm4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        xme xmeVar = (xme) concurrentLinkedQueue.remove();
                        pm4Var.i(f55Var, xmeVar.a, xmeVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && pm4Var.t) {
                            un2 un2Var = pm4Var.w;
                            un2Var.getClass();
                            un2Var.B();
                            pm4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                pm4 pm4Var2 = (pm4) this.c;
                long j3 = this.b;
                my4 my4Var = pm4Var2.m;
                aie aieVar2 = pm4Var2.l;
                if (pm4Var2.o != null) {
                    z = true;
                }
                evh.q(z);
                while (aieVar2.d() < aieVar2.c && my4Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = aieVar2.b;
                    evh.q(!arrayDeque2.isEmpty());
                    aieVar2.a.add((m55) arrayDeque2.remove());
                    my4Var.k();
                    long k2 = pm4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    ncg.d();
                    pm4Var2.u.C();
                }
                return;
        }
    }
}
