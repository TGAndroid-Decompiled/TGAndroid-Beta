package defpackage;

import java.util.concurrent.Executor;
public final class tnf {
    public final Executor a;
    public final Runnable b;

    public tnf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
