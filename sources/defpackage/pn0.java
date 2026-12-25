package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class pn0 extends b2 {
    public final Thread e;
    public final zb4 f;

    public pn0(i23 i23Var, Thread thread, zb4 zb4Var) {
        super(i23Var, true);
        this.e = thread;
        this.f = zb4Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!n46.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
