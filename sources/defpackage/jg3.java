package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class jg3 implements lef {
    public final byte a;
    public final long b;
    public final Object c;

    public jg3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                og3 og3Var = (og3) this.c;
                long j = this.b;
                synchronized (og3Var) {
                    while (og3Var.h.d() < og3Var.h.c && og3Var.i.f() <= j) {
                        yke ykeVar = og3Var.h;
                        ArrayDeque arrayDeque = ykeVar.b;
                        wyh.q(!arrayDeque.isEmpty());
                        ykeVar.a.add((n55) arrayDeque.remove());
                        og3Var.i.k();
                        long k = og3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        agg.d();
                    }
                    og3Var.c();
                }
                return;
            case 1:
                xg3 xg3Var = (xg3) this.c;
                long j2 = this.b;
                qm4 qm4Var = xg3Var.k;
                g55 g55Var = xg3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = qm4Var.k;
                qm4Var.h.h();
                if (qm4Var.o == null) {
                    wyh.q(!qm4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        ype ypeVar = (ype) concurrentLinkedQueue.remove();
                        qm4Var.i(g55Var, ypeVar.a, ypeVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && qm4Var.t) {
                            vn2 vn2Var = qm4Var.w;
                            vn2Var.getClass();
                            vn2Var.B();
                            qm4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                qm4 qm4Var2 = (qm4) this.c;
                long j3 = this.b;
                ny4 ny4Var = qm4Var2.m;
                yke ykeVar2 = qm4Var2.l;
                if (qm4Var2.o != null) {
                    z = true;
                }
                wyh.q(z);
                while (ykeVar2.d() < ykeVar2.c && ny4Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = ykeVar2.b;
                    wyh.q(!arrayDeque2.isEmpty());
                    ykeVar2.a.add((n55) arrayDeque2.remove());
                    ny4Var.k();
                    long k2 = qm4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    agg.d();
                    qm4Var2.u.C();
                }
                return;
        }
    }
}
