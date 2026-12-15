package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
public final class h2e implements s2e {
    public static final z86 b = new z86(h2e.class, (byte) 3);
    public final Object a;

    public h2e(Object obj) {
        this.a = obj;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        if (executor != null) {
            try {
                executor.execute(runnable);
                return;
            } catch (Exception e) {
                b.c().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", jo4.q("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e);
                return;
            }
        }
        zad.f("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.a;
    }

    @Override
    public final boolean isCancelled() {
        return false;
    }

    @Override
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        String obj = super.toString();
        String obj2 = this.a.toString();
        return obj + "[status=SUCCESS, result=[" + obj2 + "]]";
    }

    @Override
    public final Object get() {
        return this.a;
    }
}
