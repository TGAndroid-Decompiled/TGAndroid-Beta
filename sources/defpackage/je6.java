package defpackage;
public final class je6 implements Runnable {
    public final byte a;
    public final ue6 b;
    public final int c;

    public je6(ue6 ue6Var, int i, byte b) {
        this.a = b;
        this.b = ue6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ue6 ue6Var = this.b;
        switch (b) {
            case 0:
                ue6Var.P = false;
                ue6Var.j(i);
                return;
            case 1:
                ue6Var.P = false;
                ue6Var.j(i);
                return;
            case 2:
                ue6Var.Z0(i, null, true, null);
                return;
            default:
                ue6Var.Z0(i, null, true, null);
                return;
        }
    }
}
