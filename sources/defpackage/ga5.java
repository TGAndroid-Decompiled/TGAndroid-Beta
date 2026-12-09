package defpackage;
public final class ga5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ia5 c;
    public final uq7 d;

    public ga5(boolean[] zArr, ia5 ia5Var, uq7 uq7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ia5Var;
        this.d = uq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uq7 uq7Var = this.d;
        ia5 ia5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (ia5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        uq7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (ia5Var.m) {
                        bm.g3(this, 1000L);
                        return;
                    } else {
                        uq7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
