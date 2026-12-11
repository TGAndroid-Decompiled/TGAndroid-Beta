package defpackage;
public final class dv5 extends pj2 {
    public final x41 s;
    public jj2 w;
    public long x;
    public volatile boolean y;

    public dv5(o93 o93Var, u93 u93Var, sr4 sr4Var, int i, Object obj, x41 x41Var) {
        super(o93Var, u93Var, 2, sr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            u93 b = this.b.b(this.x);
            hab habVar = this.r;
            kd3 kd3Var = new kd3(habVar, b.e, habVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(kd3Var, x41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = kd3Var.d - this.b.e;
            this.s.a();
        } finally {
            hqe.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
