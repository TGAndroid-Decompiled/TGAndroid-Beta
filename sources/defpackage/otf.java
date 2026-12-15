package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class otf implements g2e {
    public final WeakReference a;
    public final asf b = new asf(this);

    public otf(nmf nmfVar) {
        this.a = new WeakReference(nmfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        nmf nmfVar = (nmf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && nmfVar != null) {
            nmfVar.a = null;
            nmfVar.b = null;
            nmfVar.c.i(null);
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
        return this.b.a instanceof o8e;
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
