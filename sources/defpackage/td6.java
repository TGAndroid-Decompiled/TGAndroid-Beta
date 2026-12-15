package defpackage;
public final class td6 {
    public final qd6 a;
    public final nnc b = new nnc(0.0f);
    public final nnc c = new nnc(0.0f);
    public final nnc d = new nnc(0.0f);
    public final nnc e = new nnc(0.0f);
    public final nnc f = new nnc(0.0f);
    public final nnc g = new nnc(0.0f);

    public td6(ud6 ud6Var, qd6 qd6Var) {
        this.a = qd6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        nnc nncVar = this.c;
        nnc nncVar2 = this.b;
        if (z) {
            nncVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            nncVar.c = f;
            return;
        }
        nncVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        nncVar.d(f);
    }
}
