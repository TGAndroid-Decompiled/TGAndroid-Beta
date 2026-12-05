package defpackage;
public final class r43 implements Runnable {
    public final byte a;
    public final u43 b;
    public final Throwable c;

    public r43(u43 u43Var, Throwable th, byte b) {
        this.a = b;
        this.b = u43Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(new p33(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new r23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
        }
    }
}
