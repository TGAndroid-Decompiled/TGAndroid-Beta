package defpackage;
public final class sc6 {
    public final pc6 a;
    public final ilc b = new ilc(0.0f);
    public final ilc c = new ilc(0.0f);
    public final ilc d = new ilc(0.0f);
    public final ilc e = new ilc(0.0f);
    public final ilc f = new ilc(0.0f);
    public final ilc g = new ilc(0.0f);

    public sc6(tc6 tc6Var, pc6 pc6Var) {
        this.a = pc6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        ilc ilcVar = this.c;
        ilc ilcVar2 = this.b;
        if (z) {
            ilcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            ilcVar.c = f;
            return;
        }
        ilcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        ilcVar.d(f);
    }
}
