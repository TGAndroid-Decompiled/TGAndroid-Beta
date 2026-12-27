package defpackage;
public final class rg5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final tg5 c;
    public final uy7 d;

    public rg5(boolean[] zArr, tg5 tg5Var, uy7 uy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = tg5Var;
        this.d = uy7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy7 uy7Var = this.d;
        tg5 tg5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (tg5Var.m) {
                        an.i3(this, 1000L);
                        return;
                    } else {
                        uy7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (tg5Var.m) {
                        an.i3(this, 1000L);
                        return;
                    } else {
                        uy7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
