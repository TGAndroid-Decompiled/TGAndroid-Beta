package defpackage;
public final class uu7 {
    public float a;
    public float b;
    public sza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final xu7 g;

    public uu7(xu7 xu7Var, float f, float f2) {
        this.g = xu7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            sza szaVar = new sza(new pp4(this.a));
            this.c = szaVar;
            szaVar.m = oq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new j30(this, (byte) 7));
            this.c.a(new yx0(this, (byte) 6));
        }
        sza szaVar2 = this.c;
        if (!szaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            szaVar2.b = f3;
            szaVar2.c = true;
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
        szaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            sza szaVar = this.c;
            if (szaVar == null || !szaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        sza szaVar = this.c;
        if (szaVar != null && szaVar.f) {
            szaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
