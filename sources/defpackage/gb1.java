package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class gb1 implements qd6 {
    public final WeakReference a;
    public final fb1 b = new fb1(this);

    public gb1(eb1 eb1Var) {
        this.a = new WeakReference(eb1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        eb1 eb1Var = (eb1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && eb1Var != null) {
            eb1Var.a = null;
            eb1Var.b = null;
            eb1Var.c.k(null);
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
