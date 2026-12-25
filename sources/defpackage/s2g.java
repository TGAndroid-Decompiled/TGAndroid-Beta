package defpackage;

import java.util.concurrent.Executor;
public final class s2g {
    public static final s2g d = new s2g();
    public final Runnable a;
    public final Executor b;
    public s2g c;

    public s2g() {
        this.a = null;
        this.b = null;
    }

    public s2g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
