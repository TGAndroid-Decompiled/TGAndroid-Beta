package defpackage;
public final class jw5 extends mj2 {
    public final g51 s;
    public c57 w;
    public long x;
    public volatile boolean y;

    public jw5(i93 i93Var, o93 o93Var, et4 et4Var, int i, Object obj, g51 g51Var) {
        super(i93Var, o93Var, 2, et4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = g51Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            o93 b = this.b.b(this.x);
            vbb vbbVar = this.r;
            td3 td3Var = new td3(vbbVar, b.e, vbbVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(td3Var, g51.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = td3Var.d - this.b.e;
            this.s.a();
        } finally {
            zjh.a(this.r);
        }
    }

    @Override
    public final void e() {
        this.y = true;
    }
}
