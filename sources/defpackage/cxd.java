package defpackage;

import java.util.concurrent.Executor;
public final class cxd {
    public static final cxd d = new cxd();
    public final Runnable a;
    public final Executor b;
    public cxd c;

    public cxd() {
        this.a = null;
        this.b = null;
    }

    public cxd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
