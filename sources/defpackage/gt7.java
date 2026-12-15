package defpackage;
public final class gt7 {
    public float a;
    public float b;
    public jza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final jt7 g;

    public gt7(jt7 jt7Var, float f, float f2) {
        this.g = jt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            jza jzaVar = new jza(new so4(this.a));
            this.c = jzaVar;
            jzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        jza jzaVar2 = this.c;
        if (!jzaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            jzaVar2.b = f3;
            jzaVar2.c = true;
        }
        if (f > this.a) {
            z = true;
        }
        this.d = z;
        if (z) {
            f2 = f + 0.004f;
        } else {
            f2 = f - 0.004f;
        }
        jzaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            jza jzaVar = this.c;
            if (jzaVar == null || !jzaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        jza jzaVar = this.c;
        if (jzaVar != null && jzaVar.f) {
            jzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
