package defpackage;

import java.util.concurrent.Executor;
public final class tp3 implements Executor {
    public static final tp3 a;
    public static final tp3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new tp3[]{r0};
    }

    public static tp3 valueOf(String str) {
        return (tp3) Enum.valueOf(tp3.class, str);
    }

    public static tp3[] values() {
        return (tp3[]) b.clone();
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
