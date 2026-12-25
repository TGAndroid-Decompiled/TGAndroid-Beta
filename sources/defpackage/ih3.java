package defpackage;

import java.util.concurrent.Executor;
public final class ih3 extends oc4 implements Executor {
    public static final ih3 c = new l23();
    public static final l23 d;

    static {
        ttc ttcVar = ttc.c;
        int i = g0c.a;
        if (64 >= i) {
            i = 64;
        }
        d = ttcVar.f(anf.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(t94.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
