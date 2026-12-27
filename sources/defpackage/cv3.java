package defpackage;

import java.util.concurrent.Executor;
public final class cv3 implements Executor {
    public static final cv3 a;
    public static final cv3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new cv3[]{r0};
    }

    public static cv3 valueOf(String str) {
        return (cv3) Enum.valueOf(cv3.class, str);
    }

    public static cv3[] values() {
        return (cv3[]) b.clone();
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
