package defpackage;
public final class br1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final hf9 e;
    public final float f;
    public final float h;
    public final vf9 n;
    public final fc7 r;
    public final zv1 s;

    public br1(zv1 zv1Var, boolean z, boolean z2, int i, boolean z3, hf9 hf9Var, float f, float f2, vf9 vf9Var, fc7 fc7Var) {
        this.s = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = hf9Var;
        this.f = f;
        this.h = f2;
        this.n = vf9Var;
        this.r = fc7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            zv1 zv1Var = this.s;
            if (zv1Var.md != null) {
                zv1Var.md = null;
                if (this.b) {
                    zv1Var.y6(new ar1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    zv1Var.y6(new ek1(this, this.r, (byte) 19));
                }
                zv1Var.L5(true);
            }
        }
    }
}
