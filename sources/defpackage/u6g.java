package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class u6g implements qfe {
    public final WeakReference a;
    public final g5g b = new g5g(this);

    public u6g(uzf uzfVar) {
        this.a = new WeakReference(uzfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        uzf uzfVar = (uzf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && uzfVar != null) {
            uzfVar.a = null;
            uzfVar.b = null;
            uzfVar.c.i(null);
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
        return this.b.a instanceof yle;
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
