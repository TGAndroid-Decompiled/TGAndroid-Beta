package defpackage;
public final class sv0 implements Runnable {
    public final byte a;
    public final zw0 b;
    public final String c;

    public sv0(zw0 zw0Var, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                uw0 uw0Var = zw0Var.a;
                if (uw0Var != null) {
                    uw0Var.c(str);
                    return;
                }
                return;
            default:
                zw0Var.O = false;
                zw0Var.Q = 0L;
                zw0Var.U = false;
                zw0Var.b = str;
                zw0Var.a();
                uw0 uw0Var2 = zw0Var.a;
                if (uw0Var2 != null) {
                    uw0Var2.onResume();
                    zw0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
