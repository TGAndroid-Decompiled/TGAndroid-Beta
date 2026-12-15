package defpackage;

import java.util.concurrent.Executor;
public final class izd {
    public static final izd d = new izd();
    public final Runnable a;
    public final Executor b;
    public izd c;

    public izd() {
        this.a = null;
        this.b = null;
    }

    public izd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
