package defpackage;
public final class ev5 extends pj2 {
    public final x41 s;
    public jj2 w;
    public long x;
    public volatile boolean y;

    public ev5(q93 q93Var, w93 w93Var, ur4 ur4Var, int i, Object obj, x41 x41Var) {
        super(q93Var, w93Var, 2, ur4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            w93 b = this.b.b(this.x);
            mab mabVar = this.r;
            md3 md3Var = new md3(mabVar, b.e, mabVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(md3Var, x41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = md3Var.d - this.b.e;
            this.s.a();
        } finally {
            pqe.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
