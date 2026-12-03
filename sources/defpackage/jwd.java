package defpackage;

import java.util.concurrent.Executor;
public final class jwd implements Executor {
    public static final jwd a;
    public static final jwd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new jwd[]{r0};
    }

    public static jwd[] values() {
        return (jwd[]) b.clone();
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
