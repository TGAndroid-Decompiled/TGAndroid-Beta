package defpackage;

import java.util.concurrent.Executor;
public final class izf {
    public final Executor a;
    public final Runnable b;

    public izf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
