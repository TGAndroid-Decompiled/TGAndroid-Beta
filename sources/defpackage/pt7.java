package defpackage;
public final class pt7 {
    public float a;
    public float b;
    public xxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final st7 g;

    public pt7(st7 st7Var, float f, float f2) {
        this.g = st7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            xxa xxaVar = new xxa(new op4(this.a));
            this.c = xxaVar;
            xxaVar.m = mq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new j30(this, (byte) 7));
            this.c.a(new yx0(this, (byte) 6));
        }
        xxa xxaVar2 = this.c;
        if (!xxaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            xxaVar2.b = f3;
            xxaVar2.c = true;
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
        xxaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            xxa xxaVar = this.c;
            if (xxaVar == null || !xxaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        xxa xxaVar = this.c;
        if (xxaVar != null && xxaVar.f) {
            xxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
