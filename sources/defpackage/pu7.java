package defpackage;
public final class pu7 {
    public float a;
    public float b;
    public l1b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final su7 g;

    public pu7(su7 su7Var, float f, float f2) {
        this.g = su7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            l1b l1bVar = new l1b(new to4(this.a));
            this.c = l1bVar;
            l1bVar.m = xr1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new mx0(this, (byte) 6));
        }
        l1b l1bVar2 = this.c;
        if (!l1bVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            l1bVar2.b = f3;
            l1bVar2.c = true;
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
        l1bVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            l1b l1bVar = this.c;
            if (l1bVar == null || !l1bVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        l1b l1bVar = this.c;
        if (l1bVar != null && l1bVar.f) {
            l1bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.w1();
    }
}
