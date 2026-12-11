package defpackage;
public final class a53 implements Runnable {
    public final byte a;
    public final b53 b;
    public final b33 c;

    public a53(b53 b53Var, b33 b33Var, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = b33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b33 b33Var = this.c;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            case 1:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 != null) {
                    n43Var2.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var3 = b53Var.f;
                if (n43Var3 != null) {
                    n43Var3.D(b33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
        }
    }
}
