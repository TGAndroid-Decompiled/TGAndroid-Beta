package defpackage;

import java.util.concurrent.Executor;
public final class rr3 implements Executor {
    public static final rr3 a;
    public static final rr3[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new rr3[]{r0};
    }

    public static rr3 valueOf(String str) {
        return (rr3) Enum.valueOf(rr3.class, str);
    }

    public static rr3[] values() {
        return (rr3[]) b.clone();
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
