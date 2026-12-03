package defpackage;
public final class mt5 extends hj2 {
    public final n41 s;
    public bj2 w;
    public long x;
    public volatile boolean y;

    public mt5(h93 h93Var, n93 n93Var, er4 er4Var, int i, Object obj, n41 n41Var) {
        super(h93Var, n93Var, 2, er4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = n41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            n93 b = this.b.b(this.x);
            u7b u7bVar = this.r;
            cd3 cd3Var = new cd3(u7bVar, b.e, u7bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(cd3Var, n41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = cd3Var.d - this.b.e;
            this.s.a();
        } finally {
            boe.a(this.r);
        }
    }

    @Override
    public final void e() {
        this.y = true;
    }
}
