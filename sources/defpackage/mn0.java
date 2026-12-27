package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class mn0 extends b2 {
    public final Thread e;
    public final ub4 f;

    public mn0(c23 c23Var, Thread thread, ub4 ub4Var) {
        super(c23Var, true);
        this.e = thread;
        this.f = ub4Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!i46.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
