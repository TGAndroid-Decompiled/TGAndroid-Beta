package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class jb1 implements le6 {
    public final WeakReference a;
    public final ib1 b = new ib1(this);

    public jb1(hb1 hb1Var) {
        this.a = new WeakReference(hb1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        hb1 hb1Var = (hb1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && hb1Var != null) {
            hb1Var.a = null;
            hb1Var.b = null;
            hb1Var.c.k(null);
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
