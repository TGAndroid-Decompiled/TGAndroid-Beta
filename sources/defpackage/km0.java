package defpackage;

import java.util.concurrent.locks.LockSupport;
public final class km0 extends b2 {
    public final Thread e;
    public final f64 f;

    public km0(ux2 ux2Var, Thread thread, f64 f64Var) {
        super(ux2Var, true);
        this.e = thread;
        this.f = f64Var;
    }

    @Override
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (!lv5.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
