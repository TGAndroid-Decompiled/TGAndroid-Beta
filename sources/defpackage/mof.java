package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class mof implements exd {
    public final WeakReference a;
    public final ymf b = new ymf(this);

    public mof(mhf mhfVar) {
        this.a = new WeakReference(mhfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        mhf mhfVar = (mhf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && mhfVar != null) {
            mhfVar.a = null;
            mhfVar.b = null;
            mhfVar.c.i(null);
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
        return this.b.a instanceof m3e;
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
