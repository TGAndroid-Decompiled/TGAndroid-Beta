package defpackage;

import java.util.concurrent.Executor;
public final class atd implements Executor {
    public static final atd a;
    public static final atd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new atd[]{r0};
    }

    public static atd[] values() {
        return (atd[]) b.clone();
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
