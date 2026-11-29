package defpackage;
public final class mr5 extends yi2 {
    public final o41 s;
    public nz6 w;
    public long x;
    public volatile boolean y;

    public mr5(p83 p83Var, v83 v83Var, np4 np4Var, int i, Object obj, o41 o41Var) {
        super(p83Var, v83Var, 2, np4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o41Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            v83 b = this.b.b(this.x);
            v4b v4bVar = this.r;
            kc3 kc3Var = new kc3(v4bVar, b.e, v4bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(kc3Var, o41.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                kze.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = kc3Var.d - this.b.e;
            this.s.a();
        } finally {
            wje.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
