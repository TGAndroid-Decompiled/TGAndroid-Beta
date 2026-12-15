package defpackage;
public final class jt7 {
    public float a;
    public float b;
    public mza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final mt7 g;

    public jt7(mt7 mt7Var, float f, float f2) {
        this.g = mt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        boolean z = false;
        this.f = false;
        this.b = f;
        if (this.c == null) {
            mza mzaVar = new mza(new uo4(this.a));
            this.c = mzaVar;
            mzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        mza mzaVar2 = this.c;
        if (!mzaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            mzaVar2.b = f3;
            mzaVar2.c = true;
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
        mzaVar2.c(f2);
    }

    public final boolean b() {
        if (!this.f) {
            mza mzaVar = this.c;
            if (mzaVar == null || !mzaVar.f) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void c(float f) {
        this.f = true;
        mza mzaVar = this.c;
        if (mzaVar != null && mzaVar.f) {
            mzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
