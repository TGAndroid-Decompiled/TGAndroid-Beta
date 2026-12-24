package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class qn0 extends b2 {
    public final Thread e;
    public final bc4 f;

    public qn0(k23 k23Var, Thread thread, bc4 bc4Var) {
        super(k23Var, true);
        this.e = thread;
        this.f = bc4Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!q46.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
