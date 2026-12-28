package defpackage;

import java.util.concurrent.Executor;
public final class ca4 implements Executor {
    public final byte a;
    public final cpb b;

    public ca4(cpb cpbVar, byte b) {
        this.a = b;
        this.b = cpbVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
