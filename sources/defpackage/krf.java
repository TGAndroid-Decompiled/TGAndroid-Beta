package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class krf implements b0e {
    public final WeakReference a;
    public final wpf b = new wpf(this);

    public krf(kkf kkfVar) {
        this.a = new WeakReference(kkfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        kkf kkfVar = (kkf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && kkfVar != null) {
            kkfVar.a = null;
            kkfVar.b = null;
            kkfVar.c.i(null);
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
        return this.b.a instanceof k6e;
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
