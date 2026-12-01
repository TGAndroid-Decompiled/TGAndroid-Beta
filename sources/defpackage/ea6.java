package defpackage;
public final class ea6 {
    public final ba6 a;
    public final aic b = new aic(0.0f);
    public final aic c = new aic(0.0f);
    public final aic d = new aic(0.0f);
    public final aic e = new aic(0.0f);
    public final aic f = new aic(0.0f);
    public final aic g = new aic(0.0f);

    public ea6(fa6 fa6Var, ba6 ba6Var) {
        this.a = ba6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        aic aicVar = this.c;
        aic aicVar2 = this.b;
        if (z) {
            aicVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            aicVar.c = f;
            return;
        }
        aicVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        aicVar.d(f);
    }
}
