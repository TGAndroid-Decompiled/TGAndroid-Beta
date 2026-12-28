package defpackage;
public final class o43 implements Runnable {
    public final byte a;
    public final r43 b;
    public final Throwable c;

    public o43(r43 r43Var, Throwable th, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        r43 r43Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = r43Var.f;
                if (c43Var != null) {
                    c43Var.r(new n33(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = r43Var.f;
                if (c43Var2 != null) {
                    c43Var2.r(new r23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
        }
    }
}
