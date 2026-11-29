package defpackage;
public final class po7 {
    public float a;
    public float b;
    public qsa c;
    public final qo7 d;

    public po7(qo7 qo7Var, float f, float f2) {
        this.d = qo7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            qsa qsaVar = new qsa(new bm4(this.a));
            this.c = qsaVar;
            qsaVar.m = bq1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new h20(this, (byte) 8));
            this.c.a(new hx0(this, (byte) 5));
        }
        qsa qsaVar2 = this.c;
        if (!qsaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            qsaVar2.b = f2;
            qsaVar2.c = true;
        }
        qsaVar2.c(f);
    }

    public final boolean b() {
        qsa qsaVar = this.c;
        if (qsaVar != null && qsaVar.f) {
            return true;
        }
        return false;
    }
}
