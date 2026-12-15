package defpackage;

import java.util.concurrent.Executor;
public final class mr3 implements Executor {
    public static final mr3 a;
    public static final mr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new mr3[]{r0};
    }

    public static mr3 valueOf(String str) {
        return (mr3) Enum.valueOf(mr3.class, str);
    }

    public static mr3[] values() {
        return (mr3[]) b.clone();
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
