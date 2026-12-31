package defpackage;
public final class oq7 {
    public float a;
    public float b;
    public ata c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final rq7 g;

    public oq7(rq7 rq7Var, float f, float f2) {
        this.g = rq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            ata ataVar = new ata(new dn4(this.a));
            this.c = ataVar;
            ataVar.m = vp1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new e30(this, (byte) 7));
            this.c.a(new nx0(this, (byte) 6));
        }
        ata ataVar2 = this.c;
        if (!ataVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            ataVar2.b = f3;
            ataVar2.c = true;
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
        ataVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            ata ataVar = this.c;
            if (ataVar == null || !ataVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        ata ataVar = this.c;
        if (ataVar != null && ataVar.f) {
            ataVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
