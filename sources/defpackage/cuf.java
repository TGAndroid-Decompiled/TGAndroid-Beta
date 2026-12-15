package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class cuf implements u2e {
    public final WeakReference a;
    public final osf b = new osf(this);

    public cuf(bnf bnfVar) {
        this.a = new WeakReference(bnfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        bnf bnfVar = (bnf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && bnfVar != null) {
            bnfVar.a = null;
            bnfVar.b = null;
            bnfVar.c.i(null);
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
        return this.b.a instanceof c9e;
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
