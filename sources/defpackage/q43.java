package defpackage;
public final class q43 implements Runnable {
    public final byte a;
    public final t43 b;
    public final Throwable c;

    public q43(t43 t43Var, Throwable th, byte b) {
        this.a = b;
        this.b = t43Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(new p33(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(new r23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
        }
    }
}
