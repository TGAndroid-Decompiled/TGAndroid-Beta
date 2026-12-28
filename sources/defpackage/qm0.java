package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class qm0 extends b2 {
    public final Thread e;
    public final f84 f;

    public qm0(hz2 hz2Var, Thread thread, f84 f84Var) {
        super(hz2Var, true);
        this.e = thread;
        this.f = f84Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!uy5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
