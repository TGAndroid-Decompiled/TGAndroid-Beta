package defpackage;
public final class rs5 extends ti2 {
    public final a41 s;
    public ni2 w;
    public long x;
    public volatile boolean y;

    public rs5(n83 n83Var, t83 t83Var, kq4 kq4Var, int i, Object obj, a41 a41Var) {
        super(n83Var, t83Var, 2, kq4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = a41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            t83 b = this.b.b(this.x);
            a7b a7bVar = this.r;
            ic3 ic3Var = new ic3(a7bVar, b.e, a7bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(ic3Var, a41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                x1f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = ic3Var.d - this.b.e;
            this.s.a();
        } finally {
            cne.a(this.r);
        }
    }

    @Override
    public final void e() {
        this.y = true;
    }
}
