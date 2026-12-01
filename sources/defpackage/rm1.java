package defpackage;
public final class rm1 implements Runnable {
    public final byte a;
    public final cz9 b;

    public rm1(cz9 cz9Var, byte b) {
        this.a = b;
        this.b = cz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz9 cz9Var = this.b;
        switch (b) {
            case 0:
                if (!cz9Var.N) {
                    cz9Var.N = true;
                    cz9Var.a(new rm1(cz9Var, (byte) 2), false);
                    cz9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                cz9Var.dismiss();
                return;
            case 2:
                cz9Var.getClass();
                gl.d3(new rm1(cz9Var, (byte) 4));
                return;
            case 3:
                gl.d3(new rm1(cz9Var, (byte) 5));
                return;
            case 4:
                cz9Var.c();
                return;
            default:
                cz9Var.b();
                return;
        }
    }
}
