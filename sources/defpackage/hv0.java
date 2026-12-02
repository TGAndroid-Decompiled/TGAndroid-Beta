package defpackage;
public final class hv0 implements Runnable {
    public final byte a;
    public final ow0 b;
    public final String c;

    public hv0(ow0 ow0Var, String str, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                kw0 kw0Var = ow0Var.a;
                if (kw0Var != null) {
                    kw0Var.c(str);
                    return;
                }
                return;
            default:
                ow0Var.O = false;
                ow0Var.Q = 0L;
                ow0Var.U = false;
                ow0Var.b = str;
                ow0Var.a();
                kw0 kw0Var2 = ow0Var.a;
                if (kw0Var2 != null) {
                    kw0Var2.onResume();
                    ow0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
