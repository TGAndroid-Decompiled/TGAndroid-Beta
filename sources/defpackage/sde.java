package defpackage;

import java.util.concurrent.Executor;
public final class sde implements Executor {
    public static final sde a;
    public static final sde[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new sde[]{r0};
    }

    public static sde[] values() {
        return (sde[]) b.clone();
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
