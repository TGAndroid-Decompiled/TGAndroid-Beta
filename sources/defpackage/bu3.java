package defpackage;

import java.util.concurrent.Executor;
public final class bu3 implements Executor {
    public static final bu3 a;
    public static final bu3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new bu3[]{r0};
    }

    public static bu3 valueOf(String str) {
        return (bu3) Enum.valueOf(bu3.class, str);
    }

    public static bu3[] values() {
        return (bu3[]) b.clone();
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
