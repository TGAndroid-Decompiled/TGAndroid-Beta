package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class hmf implements yud {
    public final WeakReference a;
    public final tkf b = new tkf(this);

    public hmf(hff hffVar) {
        this.a = new WeakReference(hffVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        hff hffVar = (hff) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && hffVar != null) {
            hffVar.a = null;
            hffVar.b = null;
            hffVar.c.i(null);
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
        return this.b.a instanceof h1e;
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
