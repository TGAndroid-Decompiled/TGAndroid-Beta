package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class ppf implements hyd {
    public final WeakReference a;
    public final bof b = new bof(this);

    public ppf(pif pifVar) {
        this.a = new WeakReference(pifVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        pif pifVar = (pif) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && pifVar != null) {
            pifVar.a = null;
            pifVar.b = null;
            pifVar.c.i(null);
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
        return this.b.a instanceof p4e;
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
