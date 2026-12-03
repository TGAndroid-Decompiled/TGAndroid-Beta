package defpackage;

import java.util.concurrent.Executor;
public final class oq3 implements Executor {
    public static final oq3 a;
    public static final oq3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new oq3[]{r0};
    }

    public static oq3 valueOf(String str) {
        return (oq3) Enum.valueOf(oq3.class, str);
    }

    public static oq3[] values() {
        return (oq3[]) b.clone();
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
