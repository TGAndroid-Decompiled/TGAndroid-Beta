package defpackage;
public final class au5 extends lj2 {
    public final s41 s;
    public fj2 w;
    public long x;
    public volatile boolean y;

    public au5(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, s41 s41Var) {
        super(l93Var, r93Var, 2, or4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = s41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            r93 b = this.b.b(this.x);
            q9b q9bVar = this.r;
            hd3 hd3Var = new hd3(q9bVar, b.e, q9bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(hd3Var, s41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = hd3Var.d - this.b.e;
            this.s.a();
        } finally {
            wpe.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
