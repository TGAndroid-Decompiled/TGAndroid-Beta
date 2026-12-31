package defpackage;
public final class gf6 implements Runnable {
    public final byte a;
    public final rf6 b;
    public final int c;

    public gf6(rf6 rf6Var, int i, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.P = false;
                rf6Var.j(i);
                return;
            case 1:
                rf6Var.P = false;
                rf6Var.j(i);
                return;
            case 2:
                rf6Var.Z0(i, null, true, null);
                return;
            default:
                rf6Var.Z0(i, null, true, null);
                return;
        }
    }
}
