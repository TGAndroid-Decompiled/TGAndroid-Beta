package defpackage;

import java.util.concurrent.Executor;
public final class dce {
    public static final dce d = new dce();
    public final Runnable a;
    public final Executor b;
    public dce c;

    public dce() {
        this.a = null;
        this.b = null;
    }

    public dce(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
