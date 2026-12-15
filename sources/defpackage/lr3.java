package defpackage;

import java.util.concurrent.Executor;
public final class lr3 implements Executor {
    public static final lr3 a;
    public static final lr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new lr3[]{r0};
    }

    public static lr3 valueOf(String str) {
        return (lr3) Enum.valueOf(lr3.class, str);
    }

    public static lr3[] values() {
        return (lr3[]) b.clone();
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
