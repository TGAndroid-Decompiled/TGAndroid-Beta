package defpackage;
public final class uq7 {
    public float a;
    public float b;
    public mva c;
    public boolean d;
    public boolean e;
    public final wq7 f;

    public uq7(wq7 wq7Var, float f, float f2) {
        this.f = wq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            mva mvaVar = new mva(new on4(this.a));
            this.c = mvaVar;
            mvaVar.m = cq1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new f20(this, (byte) 7));
            this.c.a(new fx0(this, (byte) 6));
        }
        mva mvaVar2 = this.c;
        boolean z = true;
        if (!mvaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            mvaVar2.b = f3;
            mvaVar2.c = true;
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
        mvaVar2.c(f2);
    }

    public final boolean b() {
        mva mvaVar = this.c;
        if (mvaVar != null && mvaVar.f) {
            return true;
        }
        return false;
    }
}
