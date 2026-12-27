package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class aqh implements wyf {
    public final WeakReference a;
    public final moh b = new moh(this);

    public aqh(ajh ajhVar) {
        this.a = new WeakReference(ajhVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ajh ajhVar = (ajh) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && ajhVar != null) {
            ajhVar.a = null;
            ajhVar.b = null;
            ajhVar.c.i(null);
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
        return this.b.a instanceof e5g;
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
