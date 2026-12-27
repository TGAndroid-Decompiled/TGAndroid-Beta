package defpackage;
public final class v08 {
    public float a;
    public float b;
    public z8b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final y08 g;

    public v08(y08 y08Var, float f, float f2) {
        this.g = y08Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            z8b z8bVar = new z8b(new mt4(this.a));
            this.c = z8bVar;
            z8bVar.m = xr1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new y30(this, (byte) 7));
            this.c.a(new yy0(this, (byte) 6));
        }
        z8b z8bVar2 = this.c;
        if (!z8bVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            z8bVar2.b = f3;
            z8bVar2.c = true;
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
        z8bVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            z8b z8bVar = this.c;
            if (z8bVar == null || !z8bVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        z8b z8bVar = this.c;
        if (z8bVar != null && z8bVar.f) {
            z8bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
