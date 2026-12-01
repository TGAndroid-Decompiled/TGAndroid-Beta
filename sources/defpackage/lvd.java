package defpackage;

import java.util.concurrent.Executor;
public final class lvd implements Executor {
    public static final lvd a;
    public static final lvd[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new lvd[]{r0};
    }

    public static lvd[] values() {
        return (lvd[]) b.clone();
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
