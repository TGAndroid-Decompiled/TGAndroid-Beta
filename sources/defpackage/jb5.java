package defpackage;
public final class jb5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final lb5 c;
    public final ls7 d;

    public jb5(boolean[] zArr, lb5 lb5Var, ls7 ls7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = lb5Var;
        this.d = ls7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ls7 ls7Var = this.d;
        lb5 lb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (lb5Var.m) {
                        bm.h3(this, 1000L);
                        return;
                    } else {
                        ls7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (lb5Var.m) {
                        bm.h3(this, 1000L);
                        return;
                    } else {
                        ls7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
