package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class qof implements ixd {
    public final WeakReference a;
    public final cnf b = new cnf(this);

    public qof(qhf qhfVar) {
        this.a = new WeakReference(qhfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        qhf qhfVar = (qhf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && qhfVar != null) {
            qhfVar.a = null;
            qhfVar.b = null;
            qhfVar.c.i(null);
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
        return this.b.a instanceof q3e;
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
