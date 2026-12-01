package defpackage;
public final class r75 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final t75 c;
    public final fo7 d;

    public r75(boolean[] zArr, t75 t75Var, fo7 fo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t75Var;
        this.d = fo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fo7 fo7Var = this.d;
        t75 t75Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (t75Var.m) {
                        gl.e3(this, 1000L);
                        return;
                    } else {
                        fo7Var.dismiss();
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
                        fo7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
