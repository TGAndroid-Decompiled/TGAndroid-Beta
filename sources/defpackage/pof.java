package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class pof implements hxd {
    public final WeakReference a;
    public final bnf b = new bnf(this);

    public pof(phf phfVar) {
        this.a = new WeakReference(phfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        phf phfVar = (phf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && phfVar != null) {
            phfVar.a = null;
            phfVar.b = null;
            phfVar.c.i(null);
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
        return this.b.a instanceof p3e;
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
