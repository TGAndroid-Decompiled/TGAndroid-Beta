package defpackage;
public final class iv0 implements Runnable {
    public final byte a;
    public final pw0 b;
    public final String c;

    public iv0(pw0 pw0Var, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                lw0 lw0Var = pw0Var.a;
                if (lw0Var != null) {
                    lw0Var.c(str);
                    return;
                }
                return;
            default:
                pw0Var.O = false;
                pw0Var.Q = 0L;
                pw0Var.U = false;
                pw0Var.b = str;
                pw0Var.a();
                lw0 lw0Var2 = pw0Var.a;
                if (lw0Var2 != null) {
                    lw0Var2.onResume();
                    pw0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
