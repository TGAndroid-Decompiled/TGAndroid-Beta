package defpackage;
public final class v95 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final x95 c;
    public final no7 d;

    public v95(boolean[] zArr, x95 x95Var, no7 no7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x95Var;
        this.d = no7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        no7 no7Var = this.d;
        x95 x95Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (x95Var.m) {
                        pm.i3(this, 1000L);
                        return;
                    } else {
                        no7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (x95Var.m) {
                        pm.i3(this, 1000L);
                        return;
                    } else {
                        no7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
