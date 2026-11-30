package defpackage;

import java.util.concurrent.Executor;
public final class lpf {
    public final Executor a;
    public final Runnable b;

    public lpf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
