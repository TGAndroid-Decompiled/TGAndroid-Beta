package defpackage;

import java.util.concurrent.Executor;
public final class ttd {
    public static final ttd d = new ttd();
    public final Runnable a;
    public final Executor b;
    public ttd c;

    public ttd() {
        this.a = null;
        this.b = null;
    }

    public ttd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
