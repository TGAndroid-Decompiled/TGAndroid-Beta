package defpackage;

import java.util.concurrent.Executor;
public final class da4 implements Executor {
    public final byte a;
    public final krb b;

    public da4(krb krbVar, byte b) {
        this.a = b;
        this.b = krbVar;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
