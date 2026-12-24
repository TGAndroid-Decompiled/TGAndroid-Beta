package defpackage;

import java.util.concurrent.Executor;
public final class s8g {
    public final Executor a;
    public final Runnable b;

    public s8g(Runnable runnable, Executor executor) {
        this.a = executor;
        this.b = runnable;
    }
}
