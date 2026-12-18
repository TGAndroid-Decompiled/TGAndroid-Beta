package defpackage;
public final class q63 implements Runnable {
    public final byte a;
    public final t63 b;
    public final Throwable c;

    public q63(t63 t63Var, Throwable th, byte b) {
        this.a = b;
        this.b = t63Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = t63Var.f;
                if (e63Var != null) {
                    e63Var.b(new p53(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = t63Var.f;
                if (e63Var2 != null) {
                    e63Var2.b(new s43(th.getMessage(), (byte) 2));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
        }
    }
}
