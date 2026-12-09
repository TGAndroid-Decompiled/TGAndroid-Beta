package defpackage;

import java.util.concurrent.Executor;
public final class kpf {
    public static final kpf d = new kpf();
    public final Runnable a;
    public final Executor b;
    public kpf c;

    public kpf() {
        this.a = null;
        this.b = null;
    }

    public kpf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
