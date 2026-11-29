package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class pl0 extends c2 {
    public final Thread e;
    public final d64 f;

    public pl0(sy2 sy2Var, Thread thread, d64 d64Var) {
        super(sy2Var, true);
        this.e = thread;
        this.f = d64Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!pt5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
