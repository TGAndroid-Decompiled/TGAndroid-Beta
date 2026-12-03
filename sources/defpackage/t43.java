package defpackage;
public final class t43 implements Runnable {
    public final byte a;
    public final u43 b;
    public final t23 c;

    public t43(u43 u43Var, t23 t23Var, byte b) {
        this.a = b;
        this.b = u43Var;
        this.c = t23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t23 t23Var = this.c;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(t23Var);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            case 1:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(t23Var);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var3 = u43Var.f;
                if (f43Var3 != null) {
                    f43Var3.a(t23Var);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
        }
    }
}
