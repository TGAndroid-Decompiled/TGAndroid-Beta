package defpackage;
public final class od6 {
    public final ld6 a;
    public final bnc b = new bnc(0.0f);
    public final bnc c = new bnc(0.0f);
    public final bnc d = new bnc(0.0f);
    public final bnc e = new bnc(0.0f);
    public final bnc f = new bnc(0.0f);
    public final bnc g = new bnc(0.0f);

    public od6(pd6 pd6Var, ld6 ld6Var) {
        this.a = ld6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        bnc bncVar = this.c;
        bnc bncVar2 = this.b;
        if (z) {
            bncVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            bncVar.c = f;
            return;
        }
        bncVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        bncVar.d(f);
    }
}
