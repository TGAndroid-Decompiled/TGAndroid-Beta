package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class vlf implements mud {
    public final WeakReference a;
    public final hkf b = new hkf(this);

    public vlf(vef vefVar) {
        this.a = new WeakReference(vefVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        vef vefVar = (vef) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && vefVar != null) {
            vefVar.a = null;
            vefVar.b = null;
            vefVar.c.i(null);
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
        return this.b.a instanceof u0e;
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
