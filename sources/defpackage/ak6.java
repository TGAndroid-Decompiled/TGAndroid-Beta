package defpackage;
public final class ak6 {
    public final xj6 a;
    public final bie b = new bie(0.0f);
    public final bie c = new bie(0.0f);
    public final bie d = new bie(0.0f);
    public final bie e = new bie(0.0f);
    public final bie f = new bie(0.0f);
    public final bie g = new bie(0.0f);

    public ak6(bk6 bk6Var, xj6 xj6Var) {
        this.a = xj6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        bie bieVar = this.c;
        bie bieVar2 = this.b;
        if (z) {
            bieVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            bieVar.c = f;
            return;
        }
        bieVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        bieVar.d(f);
    }
}
