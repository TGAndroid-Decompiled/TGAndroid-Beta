package defpackage;
public final class rm1 implements Runnable {
    public final byte a;
    public final gz9 b;

    public rm1(gz9 gz9Var, byte b) {
        this.a = b;
        this.b = gz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gz9 gz9Var = this.b;
        switch (b) {
            case 0:
                if (!gz9Var.N) {
                    gz9Var.N = true;
                    gz9Var.a(new rm1(gz9Var, (byte) 2), false);
                    gz9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                gz9Var.dismiss();
                return;
            case 2:
                gz9Var.getClass();
                gl.d3(new rm1(gz9Var, (byte) 4));
                return;
            case 3:
                gl.d3(new rm1(gz9Var, (byte) 5));
                return;
            case 4:
                gz9Var.c();
                return;
            default:
                gz9Var.b();
                return;
        }
    }
}
