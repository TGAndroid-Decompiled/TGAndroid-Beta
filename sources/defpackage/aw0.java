package defpackage;
public final class aw0 implements Runnable {
    public final byte a;
    public final hx0 b;
    public final String c;

    public aw0(hx0 hx0Var, String str, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                dx0 dx0Var = hx0Var.a;
                if (dx0Var != null) {
                    dx0Var.c(str);
                    return;
                }
                return;
            default:
                hx0Var.R = false;
                hx0Var.T = 0L;
                hx0Var.a0 = false;
                hx0Var.b = str;
                hx0Var.a();
                dx0 dx0Var2 = hx0Var.a;
                if (dx0Var2 != null) {
                    dx0Var2.onResume();
                    hx0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
