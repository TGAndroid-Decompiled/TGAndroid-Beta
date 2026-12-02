package defpackage;
public final class lt5 extends gj2 {
    public final m41 s;
    public aj2 w;
    public long x;
    public volatile boolean y;

    public lt5(g93 g93Var, m93 m93Var, dr4 dr4Var, int i, Object obj, m41 m41Var) {
        super(g93Var, m93Var, 2, dr4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = m41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            m93 b = this.b.b(this.x);
            u7b u7bVar = this.r;
            bd3 bd3Var = new bd3(u7bVar, b.e, u7bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(bd3Var, m41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = bd3Var.d - this.b.e;
            this.s.a();
        } finally {
            coe.a(this.r);
        }
    }

    @Override
    public final void e() {
        this.y = true;
    }
}
