package defpackage;
public final class a33 implements Runnable {
    public final byte a;
    public final d33 b;
    public final Throwable c;

    public a33(d33 d33Var, Throwable th, byte b) {
        this.a = b;
        this.b = d33Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        d33 d33Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = d33Var.f;
                if (p23Var != null) {
                    p23Var.f(new a23(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = d33Var.f;
                if (p23Var2 != null) {
                    p23Var2.f(new d13(th.getMessage(), (byte) 2));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
        }
    }
}
