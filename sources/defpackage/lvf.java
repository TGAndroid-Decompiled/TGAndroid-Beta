package defpackage;

import java.util.concurrent.Executor;
public final class lvf {
    public static final lvf d = new lvf();
    public final Runnable a;
    public final Executor b;
    public lvf c;

    public lvf() {
        this.a = null;
        this.b = null;
    }

    public lvf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
