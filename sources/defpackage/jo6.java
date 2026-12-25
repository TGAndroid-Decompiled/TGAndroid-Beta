package defpackage;
public final class jo6 implements Runnable {
    public final byte a;
    public final uo6 b;
    public final int c;

    public jo6(uo6 uo6Var, int i, byte b) {
        this.a = b;
        this.b = uo6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                uo6Var.P = false;
                uo6Var.j(i);
                return;
            case 1:
                uo6Var.P = false;
                uo6Var.j(i);
                return;
            case 2:
                uo6Var.Z0(i, null, true, null);
                return;
            default:
                uo6Var.Z0(i, null, true, null);
                return;
        }
    }
}
