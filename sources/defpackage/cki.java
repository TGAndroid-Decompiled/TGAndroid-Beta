package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class cki implements xsg {
    public final WeakReference a;
    public final oii b = new oii(this);

    public cki(bdi bdiVar) {
        this.a = new WeakReference(bdiVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        bdi bdiVar = (bdi) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && bdiVar != null) {
            bdiVar.a = null;
            bdiVar.b = null;
            bdiVar.c.i(null);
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
        return this.b.a instanceof gzg;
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
