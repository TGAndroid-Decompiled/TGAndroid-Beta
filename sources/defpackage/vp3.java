package defpackage;

import java.util.concurrent.Executor;
public final class vp3 implements Executor {
    public static final vp3 a;
    public static final vp3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new vp3[]{r0};
    }

    public static vp3 valueOf(String str) {
        return (vp3) Enum.valueOf(vp3.class, str);
    }

    public static vp3[] values() {
        return (vp3[]) b.clone();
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
