package defpackage;

import java.util.concurrent.Executor;
public final class slg {
    public static final slg d = new slg();
    public final Runnable a;
    public final Executor b;
    public slg c;

    public slg() {
        this.a = null;
        this.b = null;
    }

    public slg(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
