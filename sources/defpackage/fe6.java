package defpackage;
public final class fe6 {
    public final ce6 a;
    public final nqc b = new nqc(0.0f);
    public final nqc c = new nqc(0.0f);
    public final nqc d = new nqc(0.0f);
    public final nqc e = new nqc(0.0f);
    public final nqc f = new nqc(0.0f);
    public final nqc g = new nqc(0.0f);

    public fe6(ge6 ge6Var, ce6 ce6Var) {
        this.a = ce6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        nqc nqcVar = this.c;
        nqc nqcVar2 = this.b;
        if (z) {
            nqcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            nqcVar.c = f;
            return;
        }
        nqcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        nqcVar.d(f);
    }
}
