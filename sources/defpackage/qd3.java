package defpackage;

import java.util.concurrent.Executor;
public final class qd3 extends q74 implements Executor {
    public static final qd3 c = new nz2();
    public static final nz2 d;

    static {
        ufc ufcVar = ufc.c;
        int i = ymb.a;
        if (64 >= i) {
            i = 64;
        }
        d = ufcVar.e(l6f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(y44.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
