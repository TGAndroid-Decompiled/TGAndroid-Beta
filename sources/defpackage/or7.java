package defpackage;
public final class or7 {
    public float a;
    public float b;
    public jxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final rr7 g;

    public or7(rr7 rr7Var, float f, float f2) {
        this.g = rr7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            jxa jxaVar = new jxa(new ao4(this.a));
            this.c = jxaVar;
            jxaVar.m = iq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new l20(this, (byte) 7));
            this.c.a(new lx0(this, (byte) 6));
        }
        jxa jxaVar2 = this.c;
        if (!jxaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            jxaVar2.b = f3;
            jxaVar2.c = true;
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
        jxaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            jxa jxaVar = this.c;
            if (jxaVar == null || !jxaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        jxa jxaVar = this.c;
        if (jxaVar != null && jxaVar.f) {
            jxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.u1();
    }
}
