package defpackage;

import java.util.concurrent.Executor;
public final class mvf {
    public final Executor a;
    public final Runnable b;

    public mvf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
