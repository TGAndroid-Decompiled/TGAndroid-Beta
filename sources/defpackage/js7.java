package defpackage;
public final class js7 {
    public float a;
    public float b;
    public zxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ms7 g;

    public js7(ms7 ms7Var, float f, float f2) {
        this.g = ms7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            zxa zxaVar = new zxa(new eo4(this.a));
            this.c = zxaVar;
            zxaVar.m = kq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        zxa zxaVar2 = this.c;
        if (!zxaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            zxaVar2.b = f3;
            zxaVar2.c = true;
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
        zxaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            zxa zxaVar = this.c;
            if (zxaVar == null || !zxaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        zxa zxaVar = this.c;
        if (zxaVar != null && zxaVar.f) {
            zxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.z1();
    }
}
