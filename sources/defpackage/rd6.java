package defpackage;
public final class rd6 {
    public final od6 a;
    public final knc b = new knc(0.0f);
    public final knc c = new knc(0.0f);
    public final knc d = new knc(0.0f);
    public final knc e = new knc(0.0f);
    public final knc f = new knc(0.0f);
    public final knc g = new knc(0.0f);

    public rd6(sd6 sd6Var, od6 od6Var) {
        this.a = od6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        knc kncVar = this.c;
        knc kncVar2 = this.b;
        if (z) {
            kncVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            kncVar.c = f;
            return;
        }
        kncVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        kncVar.d(f);
    }
}
