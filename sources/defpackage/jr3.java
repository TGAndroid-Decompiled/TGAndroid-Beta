package defpackage;

import java.util.concurrent.Executor;
public final class jr3 implements Executor {
    public static final jr3 a;
    public static final jr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new jr3[]{r0};
    }

    public static jr3 valueOf(String str) {
        return (jr3) Enum.valueOf(jr3.class, str);
    }

    public static jr3[] values() {
        return (jr3[]) b.clone();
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
