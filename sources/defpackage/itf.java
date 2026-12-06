package defpackage;

import java.util.concurrent.Executor;
public final class itf {
    public final Executor a;
    public final Runnable b;

    public itf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
