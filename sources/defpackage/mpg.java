package defpackage;

import java.util.concurrent.Executor;
public final class mpg {
    public static final mpg d = new mpg();
    public final Runnable a;
    public final Executor b;
    public mpg c;

    public mpg() {
        this.a = null;
        this.b = null;
    }

    public mpg(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
