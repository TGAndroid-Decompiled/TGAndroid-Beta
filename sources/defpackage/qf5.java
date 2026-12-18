package defpackage;
public final class qf5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final sf5 c;
    public final mx7 d;

    public qf5(boolean[] zArr, sf5 sf5Var, mx7 mx7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = sf5Var;
        this.d = mx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mx7 mx7Var = this.d;
        sf5 sf5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (sf5Var.m) {
                        cm.g3(this, 1000L);
                        return;
                    } else {
                        mx7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (sf5Var.m) {
                        cm.g3(this, 1000L);
                        return;
                    } else {
                        mx7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
