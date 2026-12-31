package defpackage;
public final class pv0 implements Runnable {
    public final byte a;
    public final ww0 b;
    public final String c;

    public pv0(ww0 ww0Var, String str, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                sw0 sw0Var = ww0Var.a;
                if (sw0Var != null) {
                    sw0Var.c(str);
                    return;
                }
                return;
            default:
                ww0Var.R = false;
                ww0Var.T = 0L;
                ww0Var.a0 = false;
                ww0Var.b = str;
                ww0Var.a();
                sw0 sw0Var2 = ww0Var.a;
                if (sw0Var2 != null) {
                    sw0Var2.onResume();
                    ww0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
