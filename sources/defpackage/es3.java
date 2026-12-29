package defpackage;

import java.util.concurrent.Executor;
public final class es3 implements Executor {
    public static final es3 a;
    public static final es3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new es3[]{r0};
    }

    public static es3 valueOf(String str) {
        return (es3) Enum.valueOf(es3.class, str);
    }

    public static es3[] values() {
        return (es3[]) b.clone();
    }

    @Override
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override
    public final String toString() {
        return "DirectExecutor";
    }
}
