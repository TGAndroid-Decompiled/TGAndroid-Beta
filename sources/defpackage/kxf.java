package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class kxf implements d6e {
    public final WeakReference a;
    public final wvf b = new wvf(this);

    public kxf(kqf kqfVar) {
        this.a = new WeakReference(kqfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        kqf kqfVar = (kqf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && kqfVar != null) {
            kqfVar.a = null;
            kqfVar.b = null;
            kqfVar.c.i(null);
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
        return this.b.a instanceof kce;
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
