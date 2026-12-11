package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
public final class vrf implements n0e {
    public final WeakReference a;
    public final hqf b = new hqf(this);

    public vrf(vkf vkfVar) {
        this.a = new WeakReference(vkfVar);
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        this.b.c(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        vkf vkfVar = (vkf) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && vkfVar != null) {
            vkfVar.a = null;
            vkfVar.b = null;
            vkfVar.c.i(null);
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
        return this.b.a instanceof w6e;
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
