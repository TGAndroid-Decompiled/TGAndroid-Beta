package defpackage;
public final class ax0 implements Runnable {
    public final byte a;
    public final hy0 b;
    public final String c;

    public ax0(hy0 hy0Var, String str, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = hy0Var.a;
                if (cy0Var != null) {
                    cy0Var.c(str);
                    return;
                }
                return;
            default:
                hy0Var.R = false;
                hy0Var.T = 0L;
                hy0Var.a0 = false;
                hy0Var.b = str;
                hy0Var.a();
                cy0 cy0Var2 = hy0Var.a;
                if (cy0Var2 != null) {
                    cy0Var2.onResume();
                    hy0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
