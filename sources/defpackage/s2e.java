package defpackage;

import java.util.concurrent.Executor;
public final class s2e {
    public static final s2e d = new s2e();
    public final Runnable a;
    public final Executor b;
    public s2e c;

    public s2e() {
        this.a = null;
        this.b = null;
    }

    public s2e(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
