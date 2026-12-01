package defpackage;
public final class fq7 {
    public float a;
    public float b;
    public uua c;
    public boolean d;
    public boolean e;
    public final hq7 f;

    public fq7(hq7 hq7Var, float f, float f2) {
        this.f = hq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            uua uuaVar = new uua(new vm4(this.a));
            this.c = uuaVar;
            uuaVar.m = pp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new s10(this, (byte) 7));
            this.c.a(new tw0(this, (byte) 6));
        }
        uua uuaVar2 = this.c;
        boolean z = true;
        if (!uuaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            uuaVar2.b = f3;
            uuaVar2.c = true;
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
        uuaVar2.c(f2);
    }

    public final boolean b() {
        uua uuaVar = this.c;
        if (uuaVar != null && uuaVar.f) {
            return true;
        }
        return false;
    }
}
