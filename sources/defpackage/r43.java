package defpackage;
public final class r43 implements Runnable {
    public final byte a;
    public final s43 b;
    public final t23 c;

    public r43(s43 s43Var, t23 t23Var, byte b) {
        this.a = b;
        this.b = s43Var;
        this.c = t23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t23 t23Var = this.c;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(t23Var);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            case 1:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    d43Var2.r(t23Var);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var3 = s43Var.f;
                if (d43Var3 != null) {
                    d43Var3.r(t23Var);
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
        }
    }
}
