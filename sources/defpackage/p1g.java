package defpackage;

import java.util.concurrent.Executor;
public final class p1g {
    public static final p1g d = new p1g();
    public final Runnable a;
    public final Executor b;
    public p1g c;

    public p1g() {
        this.a = null;
        this.b = null;
    }

    public p1g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
