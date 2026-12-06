package defpackage;
public final class nv0 implements Runnable {
    public final byte a;
    public final uw0 b;
    public final String c;

    public nv0(uw0 uw0Var, String str, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = uw0Var.a;
                if (qw0Var != null) {
                    qw0Var.c(str);
                    return;
                }
                return;
            default:
                uw0Var.O = false;
                uw0Var.Q = 0L;
                uw0Var.U = false;
                uw0Var.b = str;
                uw0Var.a();
                qw0 qw0Var2 = uw0Var.a;
                if (qw0Var2 != null) {
                    qw0Var2.onResume();
                    uw0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
