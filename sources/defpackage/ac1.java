package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class ac1 implements uj6 {
    public final WeakReference a;
    public final zb1 b = new zb1(this);

    public ac1(yb1 yb1Var) {
        this.a = new WeakReference(yb1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        yb1 yb1Var = (yb1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && yb1Var != null) {
            yb1Var.a = null;
            yb1Var.b = null;
            yb1Var.c.k(null);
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
