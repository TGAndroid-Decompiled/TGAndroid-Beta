package defpackage;
public final class mz7 {
    public float a;
    public float b;
    public j7b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final pz7 g;

    public mz7(pz7 pz7Var, float f, float f2) {
        this.g = pz7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            j7b j7bVar = new j7b(new ns4(this.a));
            this.c = j7bVar;
            j7bVar.m = fr1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new z20(this, (byte) 7));
            this.c.a(new ey0(this, (byte) 6));
        }
        j7b j7bVar2 = this.c;
        if (!j7bVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            j7bVar2.b = f3;
            j7bVar2.c = true;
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
        j7bVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            j7b j7bVar = this.c;
            if (j7bVar == null || !j7bVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        j7b j7bVar = this.c;
        if (j7bVar != null && j7bVar.f) {
            j7bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.F1();
    }
}
