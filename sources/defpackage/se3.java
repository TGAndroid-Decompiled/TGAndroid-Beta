package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class se3 implements omf {
    public final byte a;
    public final long b;
    public final Object c;

    public se3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                xe3 xe3Var = (xe3) this.c;
                long j = this.b;
                synchronized (xe3Var) {
                    while (xe3Var.h.d() < xe3Var.h.c && xe3Var.i.f() <= j) {
                        aue aueVar = xe3Var.h;
                        ArrayDeque arrayDeque = aueVar.b;
                        a7i.q(!arrayDeque.isEmpty());
                        aueVar.a.add((t25) arrayDeque.remove());
                        xe3Var.i.k();
                        long k = xe3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        wng.d();
                    }
                    xe3Var.c();
                }
                return;
            case 1:
                gf3 gf3Var = (gf3) this.c;
                long j2 = this.b;
                dk4 dk4Var = gf3Var.k;
                m25 m25Var = gf3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = dk4Var.k;
                dk4Var.h.h();
                if (dk4Var.o == null) {
                    a7i.q(!dk4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        uye uyeVar = (uye) concurrentLinkedQueue.remove();
                        dk4Var.i(m25Var, uyeVar.a, uyeVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && dk4Var.t) {
                            hm2 hm2Var = dk4Var.w;
                            hm2Var.getClass();
                            hm2Var.D();
                            dk4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                dk4 dk4Var2 = (dk4) this.c;
                long j3 = this.b;
                xv4 xv4Var = dk4Var2.m;
                aue aueVar2 = dk4Var2.l;
                if (dk4Var2.o != null) {
                    z = true;
                }
                a7i.q(z);
                while (aueVar2.d() < aueVar2.c && xv4Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = aueVar2.b;
                    a7i.q(!arrayDeque2.isEmpty());
                    aueVar2.a.add((t25) arrayDeque2.remove());
                    xv4Var.k();
                    long k2 = dk4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    wng.d();
                    dk4Var2.u.C();
                }
                return;
        }
    }
}
