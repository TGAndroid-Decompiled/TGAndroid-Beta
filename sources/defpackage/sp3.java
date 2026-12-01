package defpackage;

import java.util.concurrent.Executor;
public final class sp3 implements Executor {
    public static final sp3 a;
    public static final sp3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new sp3[]{r0};
    }

    public static sp3 valueOf(String str) {
        return (sp3) Enum.valueOf(sp3.class, str);
    }

    public static sp3[] values() {
        return (sp3[]) b.clone();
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
