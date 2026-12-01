package defpackage;
public final class eq7 {
    public float a;
    public float b;
    public tua c;
    public boolean d;
    public boolean e;
    public final gq7 f;

    public eq7(gq7 gq7Var, float f, float f2) {
        this.f = gq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            tua tuaVar = new tua(new wm4(this.a));
            this.c = tuaVar;
            tuaVar.m = pp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new s10(this, (byte) 7));
            this.c.a(new tw0(this, (byte) 6));
        }
        tua tuaVar2 = this.c;
        boolean z = true;
        if (!tuaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            tuaVar2.b = f3;
            tuaVar2.c = true;
        }
        if (f <= this.a) {
            z = false;
        }
        this.d = z;
        if (z) {
            f2 = f + 0.004f;
        } else {
            f2 = f - 0.004f;
        }
        tuaVar2.c(f2);
    }

    public final boolean b() {
        tua tuaVar = this.c;
        if (tuaVar != null && tuaVar.f) {
            return true;
        }
        return false;
    }
}
