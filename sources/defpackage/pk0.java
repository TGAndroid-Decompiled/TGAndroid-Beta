package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class pk0 extends c2 {
    public final Thread e;
    public final i54 f;

    public pk0(vx2 vx2Var, Thread thread, i54 i54Var) {
        super(vx2Var, true);
        this.e = thread;
        this.f = i54Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!us5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
