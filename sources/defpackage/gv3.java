package defpackage;

import java.util.concurrent.Executor;
public final class gv3 implements Executor {
    public static final gv3 a;
    public static final gv3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new gv3[]{r0};
    }

    public static gv3 valueOf(String str) {
        return (gv3) Enum.valueOf(gv3.class, str);
    }

    public static gv3[] values() {
        return (gv3[]) b.clone();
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
