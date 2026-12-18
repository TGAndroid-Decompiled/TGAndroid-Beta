package defpackage;
public final class gw0 implements Runnable {
    public final byte a;
    public final nx0 b;
    public final String c;

    public gw0(nx0 nx0Var, String str, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = nx0Var.a;
                if (ix0Var != null) {
                    ix0Var.c(str);
                    return;
                }
                return;
            default:
                nx0Var.R = false;
                nx0Var.T = 0L;
                nx0Var.a0 = false;
                nx0Var.b = str;
                nx0Var.a();
                ix0 ix0Var2 = nx0Var.a;
                if (ix0Var2 != null) {
                    ix0Var2.onResume();
                    nx0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
