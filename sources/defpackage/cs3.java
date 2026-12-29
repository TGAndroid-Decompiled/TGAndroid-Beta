package defpackage;

import java.util.concurrent.Executor;
public final class cs3 implements Executor {
    public static final cs3 a;
    public static final cs3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new cs3[]{r0};
    }

    public static cs3 valueOf(String str) {
        return (cs3) Enum.valueOf(cs3.class, str);
    }

    public static cs3[] values() {
        return (cs3[]) b.clone();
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
