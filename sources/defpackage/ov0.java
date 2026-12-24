package defpackage;
public final class ov0 implements Runnable {
    public final byte a;
    public final vw0 b;
    public final String c;

    public ov0(vw0 vw0Var, String str, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = vw0Var.a;
                if (qw0Var != null) {
                    qw0Var.c(str);
                    return;
                }
                return;
            default:
                vw0Var.O = false;
                vw0Var.Q = 0L;
                vw0Var.U = false;
                vw0Var.b = str;
                vw0Var.a();
                qw0 qw0Var2 = vw0Var.a;
                if (qw0Var2 != null) {
                    qw0Var2.onResume();
                    vw0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
