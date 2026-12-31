package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class nri implements l0h {
    public final WeakReference a;
    public final zpi b = new zpi(this);

    public nri(oki okiVar) {
        this.a = new WeakReference(okiVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        oki okiVar = (oki) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && okiVar != null) {
            okiVar.a = null;
            okiVar.b = null;
            okiVar.c.i(null);
            return true;
        }
        return cancel;
    }

    @Override
    public final Object get() {
        return this.b.get();
    }

    @Override
    public final boolean isCancelled() {
        return this.b.a instanceof u6h;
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
