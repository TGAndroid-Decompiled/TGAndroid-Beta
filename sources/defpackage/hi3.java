package defpackage;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class hi3 implements oyc {
    public final byte a;
    public final long b;
    public final Object c;

    public hi3(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                mi3 mi3Var = (mi3) this.c;
                long j = this.b;
                synchronized (mi3Var) {
                    while (mi3Var.h.d() < mi3Var.h.c && mi3Var.i.f() <= j) {
                        i5c i5cVar = mi3Var.h;
                        ArrayDeque arrayDeque = i5cVar.b;
                        nif.q(!arrayDeque.isEmpty());
                        i5cVar.a.add((l85) arrayDeque.remove());
                        mi3Var.i.k();
                        long k = mi3Var.j.k();
                        if (k != -1) {
                            GLES30.glDeleteSync(k);
                        }
                        c0e.d();
                    }
                    mi3Var.c();
                }
                return;
            case 1:
                wi3 wi3Var = (wi3) this.c;
                long j2 = this.b;
                mp4 mp4Var = wi3Var.k;
                e85 e85Var = wi3Var.c;
                ConcurrentLinkedQueue concurrentLinkedQueue = mp4Var.k;
                mp4Var.h.h();
                if (mp4Var.o == null) {
                    nif.q(!mp4Var.p);
                    if (!concurrentLinkedQueue.isEmpty()) {
                        pac pacVar = (pac) concurrentLinkedQueue.remove();
                        mp4Var.i(e85Var, pacVar.a, pacVar.b, j2);
                        if (concurrentLinkedQueue.isEmpty() && mp4Var.t) {
                            pp2 pp2Var = mp4Var.w;
                            pp2Var.getClass();
                            pp2Var.z();
                            mp4Var.t = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                mp4 mp4Var2 = (mp4) this.c;
                long j3 = this.b;
                o15 o15Var = mp4Var2.m;
                i5c i5cVar2 = mp4Var2.l;
                if (mp4Var2.o != null) {
                    z = true;
                }
                nif.q(z);
                while (i5cVar2.d() < i5cVar2.c && o15Var.f() <= j3) {
                    ArrayDeque arrayDeque2 = i5cVar2.b;
                    nif.q(!arrayDeque2.isEmpty());
                    i5cVar2.a.add((l85) arrayDeque2.remove());
                    o15Var.k();
                    long k2 = mp4Var2.n.k();
                    if (k2 != -1) {
                        GLES30.glDeleteSync(k2);
                    }
                    c0e.d();
                    mp4Var2.u.G();
                }
                return;
        }
    }
}
