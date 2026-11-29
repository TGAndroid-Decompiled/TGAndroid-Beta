package defpackage;
public final class b43 implements Runnable {
    public final byte a;
    public final c43 b;
    public final b23 c;

    public b43(c43 c43Var, b23 b23Var, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = b23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b23 b23Var = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(b23Var);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            case 1:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    o33Var2.a(b23Var);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var3 = c43Var.f;
                if (o33Var3 != null) {
                    o33Var3.a(b23Var);
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
        }
    }
}
