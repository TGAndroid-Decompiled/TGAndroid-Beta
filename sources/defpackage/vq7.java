package defpackage;
public final class vq7 {
    public float a;
    public float b;
    public nva c;
    public boolean d;
    public boolean e;
    public final xq7 f;

    public vq7(xq7 xq7Var, float f, float f2) {
        this.f = xq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        float f2;
        this.b = f;
        if (this.c == null) {
            nva nvaVar = new nva(new pn4(this.a));
            this.c = nvaVar;
            nvaVar.m = cq1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new f20(this, (byte) 7));
            this.c.a(new fx0(this, (byte) 6));
        }
        nva nvaVar2 = this.c;
        boolean z = true;
        if (!nvaVar2.f) {
            float f3 = this.a;
            if (f3 == f) {
                return;
            }
            nvaVar2.b = f3;
            nvaVar2.c = true;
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
        nvaVar2.c(f2);
    }

    public final boolean b() {
        nva nvaVar = this.c;
        if (nvaVar != null && nvaVar.f) {
            return true;
        }
        return false;
    }
}
