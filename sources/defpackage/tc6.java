package defpackage;
public final class tc6 {
    public final qc6 a;
    public final rlc b = new rlc(0.0f);
    public final rlc c = new rlc(0.0f);
    public final rlc d = new rlc(0.0f);
    public final rlc e = new rlc(0.0f);
    public final rlc f = new rlc(0.0f);
    public final rlc g = new rlc(0.0f);

    public tc6(uc6 uc6Var, qc6 qc6Var) {
        this.a = qc6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        rlc rlcVar = this.c;
        rlc rlcVar2 = this.b;
        if (z) {
            rlcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            rlcVar.c = f;
            return;
        }
        rlcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        rlcVar.d(f);
    }
}
