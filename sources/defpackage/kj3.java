package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class kj3 implements nzc {
    public final byte a;
    public final long b;
    public final Object c;

    public kj3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                pj3 pj3Var = (pj3) this.c;
                long j = this.b;
                synchronized (pj3Var) {
                    while (pj3Var.h.d() < pj3Var.h.c && pj3Var.i.f() <= j) {
                        d6c d6cVar = pj3Var.h;
                        ArrayDeque arrayDeque = d6cVar.b;
                        tjf.q(!arrayDeque.isEmpty());
                        d6cVar.a.add((s95) arrayDeque.remove());
                        pj3Var.i.k();
                        long k = pj3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        i1e.d();
                    }
                    pj3Var.c();
                }
                return;
            case 1:
                yj3 yj3Var = (yj3) this.c;
                long j2 = this.b;
                qq4 qq4Var = yj3Var.k;
                l95 l95Var = yj3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = qq4Var.k;
                qq4Var.h.h();
                if (qq4Var.o == null) {
                    tjf.q(!qq4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        gbc gbcVar = (gbc) concurrentLinkedQueue.remove();
                        qq4Var.i(l95Var, gbcVar.a, gbcVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && qq4Var.t) {
                            pq2 pq2Var = qq4Var.w;
                            pq2Var.getClass();
                            pq2Var.z();
                            qq4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                qq4 qq4Var2 = (qq4) this.c;
                long j3 = this.b;
                q25 q25Var = qq4Var2.m;
                d6c d6cVar2 = qq4Var2.l;
                if (qq4Var2.o != null) {
                    z = true;
                }
                tjf.q(z);
                while (d6cVar2.d() < d6cVar2.c && q25Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = d6cVar2.b;
                    tjf.q(!arrayDeque2.isEmpty());
                    d6cVar2.a.add((s95) arrayDeque2.remove());
                    q25Var.k();
                    long k2 = qq4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    i1e.d();
                    qq4Var2.u.J();
                }
                return;
        }
    }
}
