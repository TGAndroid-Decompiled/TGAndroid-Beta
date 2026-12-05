package defpackage;
public final class ir7 {
    public float a;
    public float b;
    public axa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final lr7 g;

    public ir7(lr7 lr7Var, float f, float f2) {
        this.g = lr7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            axa axaVar = new axa(new zn4(this.a));
            this.c = axaVar;
            axaVar.m = cq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new g20(this, (byte) 7));
            this.c.a(new gx0(this, (byte) 6));
        }
        axa axaVar2 = this.c;
        if (!axaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            axaVar2.b = f3;
            axaVar2.c = true;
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
        axaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            axa axaVar = this.c;
            if (axaVar == null || !axaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        axa axaVar = this.c;
        if (axaVar != null && axaVar.f) {
            axaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.r1();
    }
}
