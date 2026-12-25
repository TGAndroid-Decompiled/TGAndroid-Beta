package defpackage;
public final class vg5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final xg5 c;
    public final jy7 d;

    public vg5(boolean[] zArr, xg5 xg5Var, jy7 jy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = xg5Var;
        this.d = jy7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy7 jy7Var = this.d;
        xg5 xg5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (xg5Var.m) {
                        cn.h3(this, 1000L);
                        return;
                    } else {
                        jy7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (xg5Var.m) {
                        cn.h3(this, 1000L);
                        return;
                    } else {
                        jy7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
