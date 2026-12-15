package defpackage;
public final class mt7 {
    public float a;
    public float b;
    public pza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final pt7 g;

    public mt7(pt7 pt7Var, float f, float f2) {
        this.g = pt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            pza pzaVar = new pza(new vo4(this.a));
            this.c = pzaVar;
            pzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        pza pzaVar2 = this.c;
        if (!pzaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            pzaVar2.b = f3;
            pzaVar2.c = true;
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
        pzaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            pza pzaVar = this.c;
            if (pzaVar == null || !pzaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        pza pzaVar = this.c;
        if (pzaVar != null && pzaVar.f) {
            pzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
