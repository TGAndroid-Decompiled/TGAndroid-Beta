package defpackage;

import java.util.concurrent.Executor;
public final class tq3 implements Executor {
    public static final tq3 a;
    public static final tq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new tq3[]{r0};
    }

    public static tq3 valueOf(String str) {
        return (tq3) Enum.valueOf(tq3.class, str);
    }

    public static tq3[] values() {
        return (tq3[]) b.clone();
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
