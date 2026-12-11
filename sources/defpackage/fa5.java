package defpackage;
public final class fa5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ha5 c;
    public final hq7 d;

    public fa5(boolean[] zArr, ha5 ha5Var, hq7 hq7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ha5Var;
        this.d = hq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq7 hq7Var = this.d;
        ha5 ha5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (ha5Var.m) {
                        am.g3(this, 1000L);
                        return;
                    } else {
                        hq7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (ha5Var.m) {
                        am.g3(this, 1000L);
                        return;
                    } else {
                        hq7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
