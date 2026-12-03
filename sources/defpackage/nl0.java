package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class nl0 extends c2 {
    public final Thread e;
    public final b74 f;

    public nl0(kz2 kz2Var, Thread thread, b74 b74Var) {
        super(kz2Var, true);
        this.e = thread;
        this.f = b74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!qv5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
