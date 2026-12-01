package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class al0 extends c2 {
    public final Thread e;
    public final f64 f;

    public al0(qy2 qy2Var, Thread thread, f64 f64Var) {
        super(qy2Var, true);
        this.e = thread;
        this.f = f64Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!uu5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
