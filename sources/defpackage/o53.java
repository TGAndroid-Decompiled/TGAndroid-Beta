package defpackage;
public final class o53 implements Runnable {
    public final byte a;
    public final p53 b;
    public final o33 c;

    public o53(p53 p53Var, o33 o33Var, byte b) {
        this.a = b;
        this.b = p53Var;
        this.c = o33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.c;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            case 1:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var3 = p53Var.f;
                if (a53Var3 != null) {
                    a53Var3.M(o33Var);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
        }
    }
}
