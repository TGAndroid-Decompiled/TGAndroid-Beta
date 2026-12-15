package defpackage;

import java.util.concurrent.Executor;
public final class uyd {
    public static final uyd d = new uyd();
    public final Runnable a;
    public final Executor b;
    public uyd c;

    public uyd() {
        this.a = null;
        this.b = null;
    }

    public uyd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
