package defpackage;
public final class qq5 extends zh2 {
    public final p31 s;
    public th2 w;
    public long x;
    public volatile boolean y;

    public qq5(q73 q73Var, w73 w73Var, ip4 ip4Var, int i, Object obj, p31 p31Var) {
        super(q73Var, w73Var, 2, ip4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = p31Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            w73 b = this.b.b(this.x);
            p4b p4bVar = this.r;
            lb3 lb3Var = new lb3(p4bVar, b.e, p4bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(lb3Var, p31.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                yye.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = lb3Var.d - this.b.e;
            this.s.a();
        } finally {
            ije.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
