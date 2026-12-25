package defpackage;
public final class s73 implements Runnable {
    public final byte a;
    public final v73 b;
    public final Throwable c;

    public s73(v73 v73Var, Throwable th, byte b) {
        this.a = b;
        this.b = v73Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        v73 v73Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = v73Var.f;
                if (g73Var != null) {
                    g73Var.b(new q63(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = v73Var.f;
                if (g73Var2 != null) {
                    g73Var2.b(new s53(th.getMessage(), (byte) 2));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
        }
    }
}
