package defpackage;
public final class m65 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final o65 c;
    public final ym7 d;

    public m65(boolean[] zArr, o65 o65Var, ym7 ym7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o65Var;
        this.d = ym7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym7 ym7Var = this.d;
        o65 o65Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (o65Var.m) {
                        hm.d3(this, 1000L);
                        return;
                    } else {
                        ym7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (o65Var.m) {
                        hm.d3(this, 1000L);
                        return;
                    } else {
                        ym7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
