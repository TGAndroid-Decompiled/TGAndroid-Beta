package defpackage;

import java.util.concurrent.Executor;
public final class tc4 implements Executor {
    public final byte a;
    public final fzb b;

    public tc4(fzb fzbVar, byte b) {
        this.a = b;
        this.b = fzbVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
