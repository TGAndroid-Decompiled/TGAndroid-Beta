package defpackage;
public final class ek6 {
    public final bk6 a;
    public final nxc b = new nxc(0.0f);
    public final nxc c = new nxc(0.0f);
    public final nxc d = new nxc(0.0f);
    public final nxc e = new nxc(0.0f);
    public final nxc f = new nxc(0.0f);
    public final nxc g = new nxc(0.0f);

    public ek6(fk6 fk6Var, bk6 bk6Var) {
        this.a = bk6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        nxc nxcVar = this.c;
        nxc nxcVar2 = this.b;
        if (z) {
            nxcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            nxcVar.c = f;
            return;
        }
        nxcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        nxcVar.d(f);
    }
}
