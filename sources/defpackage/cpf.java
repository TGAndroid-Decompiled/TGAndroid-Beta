package defpackage;

import java.util.concurrent.Executor;
public final class cpf {
    public static final cpf d = new cpf();
    public final Runnable a;
    public final Executor b;
    public cpf c;

    public cpf() {
        this.a = null;
        this.b = null;
    }

    public cpf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
