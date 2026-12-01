package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class ja1 implements bb6 {
    public final WeakReference a;
    public final ia1 b = new ia1(this);

    public ja1(ha1 ha1Var) {
        this.a = new WeakReference(ha1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ha1 ha1Var = (ha1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && ha1Var != null) {
            ha1Var.a = null;
            ha1Var.b = null;
            ha1Var.c.k(null);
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
