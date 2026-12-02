package defpackage;

import java.util.concurrent.Executor;
public final class nq3 implements Executor {
    public static final nq3 a;
    public static final nq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new nq3[]{r0};
    }

    public static nq3 valueOf(String str) {
        return (nq3) Enum.valueOf(nq3.class, str);
    }

    public static nq3[] values() {
        return (nq3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
