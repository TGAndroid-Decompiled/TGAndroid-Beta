package defpackage;
public final class as1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final hk9 e;
    public final float f;
    public final float h;
    public final vk9 n;
    public final ug7 r;
    public final zw1 s;

    public as1(zw1 zw1Var, boolean z, boolean z2, int i, boolean z3, hk9 hk9Var, float f, float f2, vk9 vk9Var, ug7 ug7Var) {
        this.s = zw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = hk9Var;
        this.f = f;
        this.h = f2;
        this.n = vk9Var;
        this.r = ug7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            zw1 zw1Var = this.s;
            if (zw1Var.nd != null) {
                zw1Var.nd = null;
                if (this.b) {
                    zw1Var.F6(new zr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    zw1Var.F6(new bl1(this, this.r, (byte) 20));
                }
                zw1Var.S5(true);
            }
        }
    }
}
