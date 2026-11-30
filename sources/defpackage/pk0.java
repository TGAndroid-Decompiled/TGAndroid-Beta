package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class pk0 extends c2 {
    public final Thread e;
    public final k54 f;

    public pk0(xx2 xx2Var, Thread thread, k54 k54Var) {
        super(xx2Var, true);
        this.e = thread;
        this.f = k54Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!xt5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
