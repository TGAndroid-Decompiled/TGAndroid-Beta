package defpackage;
public final class hw5 extends lj2 {
    public final f51 s;
    public v37 w;
    public long x;
    public volatile boolean y;

    public hw5(h93 h93Var, n93 n93Var, dt4 dt4Var, int i, Object obj, f51 f51Var) {
        super(h93Var, n93Var, 2, dt4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = f51Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            n93 b = this.b.b(this.x);
            cab cabVar = this.r;
            sd3 sd3Var = new sd3(cabVar, b.e, cabVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(sd3Var, f51.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                evh.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = sd3Var.d - this.b.e;
            this.s.a();
        } finally {
            ggh.a(this.r);
        }
    }

    @Override
    public final void e() {
        this.y = true;
    }
}
