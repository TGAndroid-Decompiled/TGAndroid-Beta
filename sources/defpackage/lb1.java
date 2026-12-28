package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class lb1 implements se6 {
    public final WeakReference a;
    public final kb1 b = new kb1(this);

    public lb1(jb1 jb1Var) {
        this.a = new WeakReference(jb1Var);
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        this.b.b(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        jb1 jb1Var = (jb1) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && jb1Var != null) {
            jb1Var.a = null;
            jb1Var.b = null;
            jb1Var.c.k(null);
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
