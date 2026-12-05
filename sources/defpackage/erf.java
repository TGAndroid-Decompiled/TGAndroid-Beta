package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class erf implements xzd {
    public final WeakReference a;
    public final qpf b = new qpf(this);

    public erf(ekf ekfVar) {
        this.a = new WeakReference(ekfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ekf ekfVar = (ekf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && ekfVar != null) {
            ekfVar.a = null;
            ekfVar.b = null;
            ekfVar.c.i(null);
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
        return this.b.a instanceof f6e;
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
