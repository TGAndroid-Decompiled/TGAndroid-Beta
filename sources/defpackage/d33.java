package defpackage;
public final class d33 implements Runnable {
    public final byte a;
    public final g33 b;
    public final Throwable c;

    public d33(g33 g33Var, Throwable th, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new c23(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(new f13(th.getMessage(), (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
