package defpackage;
public final class tt3 implements Runnable {
    public final byte a;
    public final vt3 b;
    public final wt3 c;

    public tt3(vt3 vt3Var, wt3 wt3Var, byte b) {
        this.a = b;
        this.b = vt3Var;
        this.c = wt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wt3 wt3Var = this.c;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                wt3Var.I(vt3Var.a, vt3Var.b);
                return;
            default:
                wt3Var.y(vt3Var.a, vt3Var.b);
                return;
        }
    }
}
