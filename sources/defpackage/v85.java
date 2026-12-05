package defpackage;
public final class v85 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final x85 c;
    public final gp7 d;

    public v85(boolean[] zArr, x85 x85Var, gp7 gp7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x85Var;
        this.d = gp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp7 gp7Var = this.d;
        x85 x85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (x85Var.m) {
                        pl.f3(this, 1000L);
                        return;
                    } else {
                        gp7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (x85Var.m) {
                        pl.f3(this, 1000L);
                        return;
                    } else {
                        gp7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
