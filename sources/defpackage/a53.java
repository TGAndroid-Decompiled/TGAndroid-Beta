package defpackage;
public final class a53 implements Runnable {
    public final byte a;
    public final d53 b;
    public final Throwable c;

    public a53(d53 d53Var, Throwable th, byte b) {
        this.a = b;
        this.b = d53Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(new a43(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(new c33(th.getMessage(), (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
