package defpackage;
public final class qd6 {
    public final nd6 a;
    public final inc b = new inc(0.0f);
    public final inc c = new inc(0.0f);
    public final inc d = new inc(0.0f);
    public final inc e = new inc(0.0f);
    public final inc f = new inc(0.0f);
    public final inc g = new inc(0.0f);

    public qd6(rd6 rd6Var, nd6 nd6Var) {
        this.a = nd6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        inc incVar = this.c;
        inc incVar2 = this.b;
        if (z) {
            incVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            incVar.c = f;
            return;
        }
        incVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        incVar.d(f);
    }
}
