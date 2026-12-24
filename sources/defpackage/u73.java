package defpackage;
public final class u73 implements Runnable {
    public final byte a;
    public final x73 b;
    public final Throwable c;

    public u73(x73 x73Var, Throwable th, byte b) {
        this.a = b;
        this.b = x73Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        x73 x73Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = x73Var.f;
                if (i73Var != null) {
                    i73Var.b(new s63(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = x73Var.f;
                if (i73Var2 != null) {
                    i73Var2.b(new u53(th.getMessage(), (byte) 2));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
        }
    }
}
