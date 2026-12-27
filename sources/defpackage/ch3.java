package defpackage;

import java.util.concurrent.Executor;
public final class ch3 extends jc4 implements Executor {
    public static final ch3 c = new f23();
    public static final f23 d;

    static {
        gee geeVar = gee.c;
        int i = g1c.a;
        if (64 >= i) {
            i = 64;
        }
        d = geeVar.f(u7h.b(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable) {
        d(p94.a, runnable);
    }

    @Override
    public final String toString() {
        return "Dispatchers.IO";
    }
}
