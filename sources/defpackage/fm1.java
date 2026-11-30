package defpackage;
public final class fm1 implements Runnable {
    public final byte a;
    public final dy9 b;

    public fm1(dy9 dy9Var, byte b) {
        this.a = b;
        this.b = dy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy9 dy9Var = this.b;
        switch (b) {
            case 0:
                if (!dy9Var.N) {
                    dy9Var.N = true;
                    dy9Var.a(new fm1(dy9Var, (byte) 2), false);
                    dy9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                dy9Var.dismiss();
                return;
            case 2:
                dy9Var.getClass();
                hl.d3(new fm1(dy9Var, (byte) 4));
                return;
            case 3:
                hl.d3(new fm1(dy9Var, (byte) 5));
                return;
            case 4:
                dy9Var.c();
                return;
            default:
                dy9Var.b();
                return;
        }
    }
}
