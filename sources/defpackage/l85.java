package defpackage;
public final class l85 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final n85 c;
    public final uo7 d;

    public l85(boolean[] zArr, n85 n85Var, uo7 uo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = n85Var;
        this.d = uo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uo7 uo7Var = this.d;
        n85 n85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (n85Var.m) {
                        ol.e3(this, 1000L);
                        return;
                    } else {
                        uo7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (n85Var.m) {
                        ol.e3(this, 1000L);
                        return;
                    } else {
                        uo7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
