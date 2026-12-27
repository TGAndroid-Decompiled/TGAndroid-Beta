package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class dj3 implements eke {
    public final byte a;
    public final long b;
    public final Object c;

    public dj3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ij3 ij3Var = (ij3) this.c;
                long j = this.b;
                synchronized (ij3Var) {
                    while (ij3Var.h.d() < ij3Var.h.c && ij3Var.i.f() <= j) {
                        oqd oqdVar = ij3Var.h;
                        ArrayDeque arrayDeque = oqdVar.b;
                        i4h.q(!arrayDeque.isEmpty());
                        oqdVar.a.add((o95) arrayDeque.remove());
                        ij3Var.i.k();
                        long k = ij3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        ylf.d();
                    }
                    ij3Var.c();
                }
                return;
            case 1:
                rj3 rj3Var = (rj3) this.c;
                long j2 = this.b;
                jq4 jq4Var = rj3Var.k;
                h95 h95Var = rj3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = jq4Var.k;
                jq4Var.h.h();
                if (jq4Var.o == null) {
                    i4h.q(!jq4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        vvd vvdVar = (vvd) concurrentLinkedQueue.remove();
                        jq4Var.i(h95Var, vvdVar.a, vvdVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && jq4Var.t) {
                            jq2 jq2Var = jq4Var.w;
                            jq2Var.getClass();
                            jq2Var.w();
                            jq4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                jq4 jq4Var2 = (jq4) this.c;
                long j3 = this.b;
                m25 m25Var = jq4Var2.m;
                oqd oqdVar2 = jq4Var2.l;
                if (jq4Var2.o != null) {
                    z = true;
                }
                i4h.q(z);
                while (oqdVar2.d() < oqdVar2.c && m25Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = oqdVar2.b;
                    i4h.q(!arrayDeque2.isEmpty());
                    oqdVar2.a.add((o95) arrayDeque2.remove());
                    m25Var.k();
                    long k2 = jq4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    ylf.d();
                    jq4Var2.u.C();
                }
                return;
        }
    }
}
