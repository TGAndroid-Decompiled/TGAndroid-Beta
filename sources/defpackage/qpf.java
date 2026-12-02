package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class qpf implements iyd {
    public final WeakReference a;
    public final cof b = new cof(this);

    public qpf(qif qifVar) {
        this.a = new WeakReference(qifVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        qif qifVar = (qif) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && qifVar != null) {
            qifVar.a = null;
            qifVar.b = null;
            qifVar.c.i(null);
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
        return this.b.a instanceof q4e;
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
