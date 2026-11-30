package defpackage;
public final class r55 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final t55 c;
    public final dm7 d;

    public r55(boolean[] zArr, t55 t55Var, dm7 dm7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t55Var;
        this.d = dm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm7 dm7Var = this.d;
        t55 t55Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (t55Var.m) {
                        gl.e3(this, 1000L);
                        return;
                    } else {
                        dm7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (t55Var.m) {
                        gl.e3(this, 1000L);
                        return;
                    } else {
                        dm7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
