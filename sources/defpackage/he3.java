package defpackage;

import java.util.concurrent.Executor;
public final class he3 extends k84 implements Executor {
    public static final he3 c = new d03();
    public static final d03 d;

    static {
        tmc tmcVar = tmc.c;
        int i = ptb.a;
        if (64 >= i) {
            i = 64;
        }
        d = tmcVar.f(jef.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(t54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
