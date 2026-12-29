package defpackage;

import java.util.concurrent.Executor;
public final class arg implements Executor {
    public static final arg a;
    public static final arg[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new arg[]{r0};
    }

    public static arg[] values() {
        return (arg[]) b.clone();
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
