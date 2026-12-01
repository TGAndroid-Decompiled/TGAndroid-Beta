package defpackage;
public final class r75 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final t75 c;
    public final eo7 d;

    public r75(boolean[] zArr, t75 t75Var, eo7 eo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t75Var;
        this.d = eo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo7 eo7Var = this.d;
        t75 t75Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (t75Var.m) {
                        gl.e3(this, 1000L);
                        return;
                    } else {
                        eo7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (t75Var.m) {
                        gl.e3(this, 1000L);
                        return;
                    } else {
                        eo7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
