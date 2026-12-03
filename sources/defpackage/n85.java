package defpackage;
public final class n85 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final p85 c;
    public final vo7 d;

    public n85(boolean[] zArr, p85 p85Var, vo7 vo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p85Var;
        this.d = vo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo7 vo7Var = this.d;
        p85 p85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (p85Var.m) {
                        pl.f3(this, 1000L);
                        return;
                    } else {
                        vo7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (p85Var.m) {
                        pl.f3(this, 1000L);
                        return;
                    } else {
                        vo7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
