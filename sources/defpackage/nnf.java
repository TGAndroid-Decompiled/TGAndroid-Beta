package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class nnf implements ewd {
    public final WeakReference a;
    public final zlf b = new zlf(this);

    public nnf(ngf ngfVar) {
        this.a = new WeakReference(ngfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ngf ngfVar = (ngf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && ngfVar != null) {
            ngfVar.a = null;
            ngfVar.b = null;
            ngfVar.c.i(null);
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
        return this.b.a instanceof n2e;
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
