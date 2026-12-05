package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class nl0 extends c2 {
    public final Thread e;
    public final a74 f;

    public nl0(jz2 jz2Var, Thread thread, a74 a74Var) {
        super(jz2Var, true);
        this.e = thread;
        this.f = a74Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!yv5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
