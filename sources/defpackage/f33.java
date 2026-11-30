package defpackage;
public final class f33 implements Runnable {
    public final byte a;
    public final g33 b;
    public final g13 c;

    public f33(g33 g33Var, g13 g13Var, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = g13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g13 g13Var = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            case 1:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var3 = g33Var.f;
                if (s23Var3 != null) {
                    s23Var3.a(g13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
