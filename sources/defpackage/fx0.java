package defpackage;
public final class fx0 implements Runnable {
    public final byte a;
    public final my0 b;
    public final String c;

    public fx0(my0 my0Var, String str, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                hy0 hy0Var = my0Var.a;
                if (hy0Var != null) {
                    hy0Var.c(str);
                    return;
                }
                return;
            default:
                my0Var.R = false;
                my0Var.T = 0L;
                my0Var.a0 = false;
                my0Var.b = str;
                my0Var.a();
                hy0 hy0Var2 = my0Var.a;
                if (hy0Var2 != null) {
                    hy0Var2.onResume();
                    my0Var.a.loadUrl(str);
                    return;
                }
                return;
        }
    }
}
