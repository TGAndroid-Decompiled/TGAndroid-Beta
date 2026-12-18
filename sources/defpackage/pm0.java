package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class pm0 extends b2 {
    public final Thread e;
    public final ua4 f;

    public pm0(i13 i13Var, Thread thread, ua4 ua4Var) {
        super(i13Var, true);
        this.e = thread;
        this.f = ua4Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!j36.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
