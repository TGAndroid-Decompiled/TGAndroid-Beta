package defpackage;

import java.util.concurrent.Executor;
public final class o9e {
    public static final o9e d = new o9e();
    public final Runnable a;
    public final Executor b;
    public o9e c;

    public o9e() {
        this.a = null;
        this.b = null;
    }

    public o9e(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
