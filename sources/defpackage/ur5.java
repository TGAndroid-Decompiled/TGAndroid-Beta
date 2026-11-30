package defpackage;
public final class ur5 extends ai2 {
    public final p31 s;
    public uh2 w;
    public long x;
    public volatile boolean y;

    public ur5(t73 t73Var, z73 z73Var, np4 np4Var, int i, Object obj, p31 p31Var) {
        super(t73Var, z73Var, 2, np4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = p31Var;
    }

    @Override
    public final void a() {
        boolean z;
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            z73 b = this.b.b(this.x);
            v5b v5bVar = this.r;
            ob3 ob3Var = new ob3(v5bVar, b.e, v5bVar.open(b));
            while (!this.y) {
                int b2 = this.s.a.b(ob3Var, p31.s);
                boolean z2 = false;
                if (b2 != 1) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.p(z);
                if (b2 == 0) {
                    z2 = true;
                    continue;
                }
                if (!z2) {
                    break;
                }
            }
            this.x = ob3Var.d - this.b.e;
            this.s.a();
        } finally {
            tle.a(this.r);
        }
    }

    @Override
    public final void c() {
        this.y = true;
    }
}
