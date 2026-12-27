package defpackage;
public final class ts1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final vl9 e;
    public final float f;
    public final float h;
    public final jm9 n;
    public final vh7 r;
    public final rx1 s;

    public ts1(rx1 rx1Var, boolean z, boolean z2, int i, boolean z3, vl9 vl9Var, float f, float f2, jm9 jm9Var, vh7 vh7Var) {
        this.s = rx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = vl9Var;
        this.f = f;
        this.h = f2;
        this.n = jm9Var;
        this.r = vh7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            rx1 rx1Var = this.s;
            if (rx1Var.sd != null) {
                rx1Var.sd = null;
                if (this.b) {
                    rx1Var.G6(new ss1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    rx1Var.G6(new xk1(this, this.r, (byte) 21));
                }
                rx1Var.T5(true);
            }
        }
    }
}
