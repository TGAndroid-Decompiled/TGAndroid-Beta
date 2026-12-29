package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class mb1 implements we6 {
    public final WeakReference a;
    public final lb1 b = new lb1(this);

    public mb1(kb1 kb1Var) {
        this.a = new WeakReference(kb1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        kb1 kb1Var = (kb1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && kb1Var != null) {
            kb1Var.a = null;
            kb1Var.b = null;
            kb1Var.c.k(null);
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
