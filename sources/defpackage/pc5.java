package defpackage;
public final class pc5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final rc5 c;
    public final ts7 d;

    public pc5(boolean[] zArr, rc5 rc5Var, ts7 ts7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rc5Var;
        this.d = ts7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ts7 ts7Var = this.d;
        rc5 rc5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (rc5Var.m) {
                        nm.i3(this, 1000L);
                        return;
                    } else {
                        ts7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (rc5Var.m) {
                        nm.i3(this, 1000L);
                        return;
                    } else {
                        ts7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
