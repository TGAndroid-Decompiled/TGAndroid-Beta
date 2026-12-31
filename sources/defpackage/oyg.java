package defpackage;

import java.util.concurrent.Executor;
public final class oyg implements Executor {
    public static final oyg a;
    public static final oyg[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new oyg[]{r0};
    }

    public static oyg[] values() {
        return (oyg[]) b.clone();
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
