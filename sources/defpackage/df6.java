package defpackage;
public final class df6 implements Runnable {
    public final byte a;
    public final of6 b;
    public final int c;

    public df6(of6 of6Var, int i, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                of6Var.P = false;
                of6Var.j(i);
                return;
            case 1:
                of6Var.P = false;
                of6Var.j(i);
                return;
            case 2:
                of6Var.Z0(i, null, true, null);
                return;
            default:
                of6Var.Z0(i, null, true, null);
                return;
        }
    }
}
