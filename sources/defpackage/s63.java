package defpackage;
public final class s63 implements Runnable {
    public final byte a;
    public final t63 b;
    public final t43 c;

    public s63(t63 t63Var, t43 t43Var, byte b) {
        this.a = b;
        this.b = t63Var;
        this.c = t43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t43 t43Var = this.c;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = t63Var.f;
                if (e63Var != null) {
                    e63Var.b(t43Var);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            case 1:
                e63 e63Var2 = t63Var.f;
                if (e63Var2 != null) {
                    e63Var2.b(t43Var);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var3 = t63Var.f;
                if (e63Var3 != null) {
                    e63Var3.b(t43Var);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
        }
    }
}
