package defpackage;
public final class ex0 implements Runnable {
    public final byte a;
    public final ly0 b;
    public final String c;

    public ex0(ly0 ly0Var, String str, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                gy0 gy0Var = ly0Var.a;
                if (gy0Var != null) {
                    gy0Var.c(str);
                    return;
                }
                return;
            default:
                ly0Var.R = false;
                ly0Var.T = 0L;
                ly0Var.a0 = false;
                ly0Var.b = str;
                ly0Var.a();
                gy0 gy0Var2 = ly0Var.a;
                if (gy0Var2 != null) {
                    gy0Var2.onResume();
                    ly0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
