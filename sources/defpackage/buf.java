package defpackage;

import java.util.concurrent.Executor;
public final class buf {
    public final Executor a;
    public final Runnable b;

    public buf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
