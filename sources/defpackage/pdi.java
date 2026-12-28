package defpackage;

import java.util.concurrent.Executor;
public final class pdi {
    public static final pdi d = new pdi();
    public final Runnable a;
    public final Executor b;
    public pdi c;

    public pdi() {
        this.a = null;
        this.b = null;
    }

    public pdi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
