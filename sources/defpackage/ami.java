package defpackage;

import java.util.concurrent.Executor;
public final class ami {
    public final Executor a;
    public final Runnable b;

    public ami(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
