package defpackage;

import java.util.concurrent.Executor;
public final class jxd {
    public static final jxd d = new jxd();
    public final Runnable a;
    public final Executor b;
    public jxd c;

    public jxd() {
        this.a = null;
        this.b = null;
    }

    public jxd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
