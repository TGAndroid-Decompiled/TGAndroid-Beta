package defpackage;

import java.util.concurrent.Executor;
public final class ssd {
    public static final ssd d = new ssd();
    public final Runnable a;
    public final Executor b;
    public ssd c;

    public ssd() {
        this.a = null;
        this.b = null;
    }

    public ssd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
