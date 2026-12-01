package defpackage;
public final class s75 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final u75 c;
    public final fo7 d;

    public s75(boolean[] zArr, u75 u75Var, fo7 fo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = u75Var;
        this.d = fo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fo7 fo7Var = this.d;
        u75 u75Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (u75Var.m) {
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
                    if (u75Var.m) {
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
