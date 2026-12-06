package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class tl0 extends c2 {
    public final Thread e;
    public final e74 f;

    public tl0(oz2 oz2Var, Thread thread, e74 e74Var) {
        super(oz2Var, true);
        this.e = thread;
        this.f = e74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!dw5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
