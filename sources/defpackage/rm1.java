package defpackage;
public final class rm1 implements Runnable {
    public final byte a;
    public final fz9 b;

    public rm1(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                if (!fz9Var.N) {
                    fz9Var.N = true;
                    fz9Var.a(new rm1(fz9Var, (byte) 2), false);
                    fz9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                fz9Var.dismiss();
                return;
            case 2:
                fz9Var.getClass();
                gl.d3(new rm1(fz9Var, (byte) 4));
                return;
            case 3:
                gl.d3(new rm1(fz9Var, (byte) 5));
                return;
            case 4:
                fz9Var.c();
                return;
            default:
                fz9Var.b();
                return;
        }
    }
}
