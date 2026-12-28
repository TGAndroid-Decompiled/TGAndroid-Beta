package defpackage;
public final class q43 implements Runnable {
    public final byte a;
    public final r43 b;
    public final s23 c;

    public q43(r43 r43Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = s23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s23 s23Var = this.c;
        r43 r43Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = r43Var.f;
                if (c43Var != null) {
                    c43Var.r(s23Var);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            case 1:
                c43 c43Var2 = r43Var.f;
                if (c43Var2 != null) {
                    c43Var2.r(s23Var);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var3 = r43Var.f;
                if (c43Var3 != null) {
                    c43Var3.r(s23Var);
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
        }
    }
}
