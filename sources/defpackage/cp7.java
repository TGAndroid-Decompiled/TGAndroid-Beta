package defpackage;
public final class cp7 {
    public float a;
    public float b;
    public pta c;
    public boolean d;
    public boolean e;
    public final ep7 f;

    public cp7(ep7 ep7Var, float f, float f2) {
        this.f = ep7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            pta ptaVar = new pta(new yl4(this.a));
            this.c = ptaVar;
            ptaVar.m = dp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new h10(this, (byte) 8));
            this.c.a(new iw0(this, (byte) 5));
        }
        pta ptaVar2 = this.c;
        boolean z = true;
        if (!ptaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            ptaVar2.b = f3;
            ptaVar2.c = true;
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
        ptaVar2.c(f2);
    }

    public final boolean b() {
        pta ptaVar = this.c;
        if (ptaVar != null && ptaVar.f) {
            return true;
        }
        return false;
    }
}
