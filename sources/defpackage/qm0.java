package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class qm0 extends b2 {
    public final Thread e;
    public final g84 f;

    public qm0(jz2 jz2Var, Thread thread, g84 g84Var) {
        super(jz2Var, true);
        this.e = thread;
        this.f = g84Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!vy5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
