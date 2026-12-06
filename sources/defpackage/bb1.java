package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class bb1 implements lc6 {
    public final WeakReference a;
    public final ab1 b = new ab1(this);

    public bb1(za1 za1Var) {
        this.a = new WeakReference(za1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        za1 za1Var = (za1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && za1Var != null) {
            za1Var.a = null;
            za1Var.b = null;
            za1Var.c.k(null);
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
