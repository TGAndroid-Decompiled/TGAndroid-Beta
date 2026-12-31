package defpackage;

import java.util.concurrent.Executor;
public final class c84 implements Executor {
    public final byte a;
    public final zjb b;

    public c84(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
