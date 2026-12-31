package defpackage;
public final class c33 implements Runnable {
    public final byte a;
    public final d33 b;
    public final e13 c;

    public c33(d33 d33Var, e13 e13Var, byte b) {
        this.a = b;
        this.b = d33Var;
        this.c = e13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e13 e13Var = this.c;
        d33 d33Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = d33Var.f;
                if (p23Var != null) {
                    p23Var.f(e13Var);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            case 1:
                p23 p23Var2 = d33Var.f;
                if (p23Var2 != null) {
                    p23Var2.f(e13Var);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var3 = d33Var.f;
                if (p23Var3 != null) {
                    p23Var3.f(e13Var);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
        }
    }
}
