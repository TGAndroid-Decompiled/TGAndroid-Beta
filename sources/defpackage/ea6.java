package defpackage;
public final class ea6 {
    public final ba6 a;
    public final gic b = new gic(0.0f);
    public final gic c = new gic(0.0f);
    public final gic d = new gic(0.0f);
    public final gic e = new gic(0.0f);
    public final gic f = new gic(0.0f);
    public final gic g = new gic(0.0f);

    public ea6(fa6 fa6Var, ba6 ba6Var) {
        this.a = ba6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        gic gicVar = this.c;
        gic gicVar2 = this.b;
        if (z) {
            gicVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            gicVar.c = f;
            return;
        }
        gicVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        gicVar.d(f);
    }
}
