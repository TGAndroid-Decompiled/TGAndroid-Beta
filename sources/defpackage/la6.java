package defpackage;
public final class la6 {
    public final ia6 a;
    public final jkf b = new jkf(0.0f);
    public final jkf c = new jkf(0.0f);
    public final jkf d = new jkf(0.0f);
    public final jkf e = new jkf(0.0f);
    public final jkf f = new jkf(0.0f);
    public final jkf g = new jkf(0.0f);

    public la6(ma6 ma6Var, ia6 ia6Var) {
        this.a = ia6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        jkf jkfVar = this.c;
        jkf jkfVar2 = this.b;
        if (z) {
            jkfVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            jkfVar.c = f;
            return;
        }
        jkfVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        jkfVar.d(f);
    }
}
