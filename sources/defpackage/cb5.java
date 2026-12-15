package defpackage;
public final class cb5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final eb5 c;
    public final jr7 d;

    public cb5(boolean[] zArr, eb5 eb5Var, jr7 jr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = eb5Var;
        this.d = jr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jr7 jr7Var = this.d;
        eb5 eb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (eb5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        jr7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (eb5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        jr7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
