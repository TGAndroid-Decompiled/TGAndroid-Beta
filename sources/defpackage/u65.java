package defpackage;
public final class u65 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final w65 c;
    public final fn7 d;

    public u65(boolean[] zArr, w65 w65Var, fn7 fn7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = w65Var;
        this.d = fn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fn7 fn7Var = this.d;
        w65 w65Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (w65Var.m) {
                        hl.e3(this, 1000L);
                        return;
                    } else {
                        fn7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (w65Var.m) {
                        hl.e3(this, 1000L);
                        return;
                    } else {
                        fn7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
