package defpackage;
public final class bq7 {
    public float a;
    public float b;
    public qua c;
    public boolean d;
    public boolean e;
    public final dq7 f;

    public bq7(dq7 dq7Var, float f, float f2) {
        this.f = dq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            qua quaVar = new qua(new vm4(this.a));
            this.c = quaVar;
            quaVar.m = pp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new s10(this, (byte) 7));
            this.c.a(new tw0(this, (byte) 6));
        }
        qua quaVar2 = this.c;
        boolean z = true;
        if (!quaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            quaVar2.b = f3;
            quaVar2.c = true;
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
        quaVar2.c(f2);
    }

    public final boolean b() {
        qua quaVar = this.c;
        if (quaVar != null && quaVar.f) {
            return true;
        }
        return false;
    }
}
