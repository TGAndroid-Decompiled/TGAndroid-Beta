package defpackage;
public final class ur3 implements Runnable {
    public final byte a;
    public final wr3 b;
    public final xr3 c;

    public ur3(wr3 wr3Var, xr3 xr3Var, byte b) {
        this.a = b;
        this.b = wr3Var;
        this.c = xr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xr3 xr3Var = this.c;
        wr3 wr3Var = this.b;
        switch (b) {
            case 0:
                xr3Var.I(wr3Var.a, wr3Var.b);
                return;
            default:
                xr3Var.y(wr3Var.a, wr3Var.b);
                return;
        }
    }
}
