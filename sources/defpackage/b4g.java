package defpackage;

import java.util.concurrent.Executor;
public final class b4g {
    public static final b4g d = new b4g();
    public final Runnable a;
    public final Executor b;
    public b4g c;

    public b4g() {
        this.a = null;
        this.b = null;
    }

    public b4g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
