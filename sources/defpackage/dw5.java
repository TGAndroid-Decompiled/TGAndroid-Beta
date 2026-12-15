package defpackage;
public final class dw5 extends bk2 {
    public final x41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public dw5(ca3 ca3Var, ia3 ia3Var, is4 is4Var, int i, Object obj, x41 x41Var) {
        super(ca3Var, ia3Var, 2, is4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.x);
            acb acbVar = this.r;
            yd3 yd3Var = new yd3(acbVar, b.e, acbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(yd3Var, x41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                o7f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = yd3Var.d - this.b.e;
            this.s.a();
        } finally {
            use.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
