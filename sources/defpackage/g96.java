package defpackage;
public final class g96 {
    public final d96 a;
    public final ygc b = new ygc(0.0f);
    public final ygc c = new ygc(0.0f);
    public final ygc d = new ygc(0.0f);
    public final ygc e = new ygc(0.0f);
    public final ygc f = new ygc(0.0f);
    public final ygc g = new ygc(0.0f);

    public g96(h96 h96Var, d96 d96Var) {
        this.a = d96Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        ygc ygcVar = this.c;
        ygc ygcVar2 = this.b;
        if (z) {
            ygcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            ygcVar.c = f;
            return;
        }
        ygcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        ygcVar.d(f);
    }
}
