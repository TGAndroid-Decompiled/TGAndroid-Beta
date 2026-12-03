package defpackage;

import java.util.concurrent.Executor;
public final class nrf {
    public final Executor a;
    public final Runnable b;

    public nrf(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
