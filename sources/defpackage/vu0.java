package defpackage;
public final class vu0 implements Runnable {
    public final byte a;
    public final cw0 b;
    public final String c;

    public vu0(cw0 cw0Var, String str, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                yv0 yv0Var = cw0Var.a;
                if (yv0Var != null) {
                    yv0Var.c(str);
                    return;
                }
                return;
            default:
                cw0Var.O = false;
                cw0Var.Q = 0L;
                cw0Var.U = false;
                cw0Var.b = str;
                cw0Var.a();
                yv0 yv0Var2 = cw0Var.a;
                if (yv0Var2 != null) {
                    yv0Var2.onResume();
                    cw0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
