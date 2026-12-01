package defpackage;

import java.util.concurrent.Executor;
public final class tlf {
    public static final tlf d = new tlf();
    public final Runnable a;
    public final Executor b;
    public tlf c;

    public tlf() {
        this.a = null;
        this.b = null;
    }

    public tlf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
