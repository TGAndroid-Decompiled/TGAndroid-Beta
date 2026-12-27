package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class tc1 implements xk6 {
    public final WeakReference a;
    public final sc1 b = new sc1(this);

    public tc1(rc1 rc1Var) {
        this.a = new WeakReference(rc1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        rc1 rc1Var = (rc1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && rc1Var != null) {
            rc1Var.a = null;
            rc1Var.b = null;
            rc1Var.c.k(null);
        }
        return cancel;
    }

    @Override
    public final Object get() {
        return this.b.get();
    }

    @Override
    public final boolean isCancelled() {
        return this.b.a instanceof u3;
    }

    @Override
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
