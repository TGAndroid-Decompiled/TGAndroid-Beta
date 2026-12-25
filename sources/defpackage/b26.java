package defpackage;
public final class b26 extends fm2 {
    public final m61 s;
    public la7 w;
    public long x;
    public volatile boolean y;

    public b26(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, m61 m61Var) {
        super(kc3Var, qc3Var, 2, gx4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = m61Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            qc3 b = this.b.b(this.x);
            rkb rkbVar = this.r;
            vg3 vg3Var = new vg3(rkbVar, b.e, rkbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(vg3Var, m61.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = vg3Var.d - this.b.e;
            this.s.a();
        } finally {
            w4f.a(this.r);
        }
    }

    @Override
    public final void i() {
        this.y = true;
    }
}
