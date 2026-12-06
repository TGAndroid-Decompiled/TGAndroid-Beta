package defpackage;

import java.util.concurrent.Executor;
public final class vd3 extends t74 implements Executor {
    public static final vd3 c = new rz2();
    public static final rz2 d;

    static {
        qhc qhcVar = qhc.c;
        int i = tob.a;
        if (64 >= i) {
            i = 64;
        }
        d = qhcVar.e(j8f.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        c(c54.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
