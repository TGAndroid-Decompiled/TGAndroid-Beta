package defpackage;
public final class kt7 {
    public float a;
    public float b;
    public nza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final nt7 g;

    public kt7(nt7 nt7Var, float f, float f2) {
        this.g = nt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            nza nzaVar = new nza(new vo4(this.a));
            this.c = nzaVar;
            nzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        nza nzaVar2 = this.c;
        if (!nzaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            nzaVar2.b = f3;
            nzaVar2.c = true;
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
        nzaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            nza nzaVar = this.c;
            if (nzaVar == null || !nzaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        nza nzaVar = this.c;
        if (nzaVar != null && nzaVar.f) {
            nzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
