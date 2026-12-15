package defpackage;

import java.util.concurrent.Executor;
public final class gzd {
    public static final gzd d = new gzd();
    public final Runnable a;
    public final Executor b;
    public gzd c;

    public gzd() {
        this.a = null;
        this.b = null;
    }

    public gzd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
