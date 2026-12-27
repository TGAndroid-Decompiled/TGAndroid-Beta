package defpackage;

import java.util.concurrent.Executor;
public final class rd4 implements Executor {
    public final byte a;
    public final a1c b;

    public rd4(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
