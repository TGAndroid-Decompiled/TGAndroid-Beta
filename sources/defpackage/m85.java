package defpackage;
public final class m85 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final o85 c;
    public final vo7 d;

    public m85(boolean[] zArr, o85 o85Var, vo7 vo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o85Var;
        this.d = vo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo7 vo7Var = this.d;
        o85 o85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (o85Var.m) {
                        ol.e3(this, 1000L);
                        return;
                    } else {
                        vo7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (o85Var.m) {
                        ol.e3(this, 1000L);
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
