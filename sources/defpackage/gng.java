package defpackage;

import java.util.concurrent.Executor;
public final class gng implements Executor {
    public static final gng a;
    public static final gng[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new gng[]{r0};
    }

    public static gng[] values() {
        return (gng[]) b.clone();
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
