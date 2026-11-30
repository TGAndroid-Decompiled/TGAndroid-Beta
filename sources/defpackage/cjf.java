package defpackage;

import java.util.concurrent.Executor;
public final class cjf {
    public static final cjf d = new cjf();
    public final Runnable a;
    public final Executor b;
    public cjf c;

    public cjf() {
        this.a = null;
        this.b = null;
    }

    public cjf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
