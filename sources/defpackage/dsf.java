package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class dsf implements u0e {
    public final WeakReference a;
    public final pqf b = new pqf(this);

    public dsf(dlf dlfVar) {
        this.a = new WeakReference(dlfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        dlf dlfVar = (dlf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && dlfVar != null) {
            dlfVar.a = null;
            dlfVar.b = null;
            dlfVar.c.i(null);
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
        return this.b.a instanceof d7e;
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
