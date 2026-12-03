package defpackage;
public final class mt3 implements Runnable {
    public final byte a;
    public final ot3 b;
    public final pt3 c;

    public mt3(ot3 ot3Var, pt3 pt3Var, byte b) {
        this.a = b;
        this.b = ot3Var;
        this.c = pt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pt3 pt3Var = this.c;
        ot3 ot3Var = this.b;
        switch (b) {
            case 0:
                pt3Var.I(ot3Var.a, ot3Var.b);
                return;
            default:
                pt3Var.y(ot3Var.a, ot3Var.b);
                return;
        }
    }
}
