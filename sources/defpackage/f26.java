package defpackage;
public final class f26 extends hm2 {
    public final o61 s;
    public ab7 w;
    public long x;
    public volatile boolean y;

    public f26(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, o61 o61Var) {
        super(mc3Var, sc3Var, 2, ix4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o61Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            sc3 b = this.b.b(this.x);
            qlb qlbVar = this.r;
            xg3 xg3Var = new xg3(qlbVar, b.e, qlbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(xg3Var, o61.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = xg3Var.d - this.b.e;
            this.s.a();
        } finally {
            b6f.a(this.r);
        }
    }

    @Override
    public final void i() {
        this.y = true;
    }
}
