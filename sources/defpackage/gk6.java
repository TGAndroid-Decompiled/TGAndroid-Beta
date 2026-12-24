package defpackage;
public final class gk6 {
    public final dk6 a;
    public final vyc b = new vyc(0.0f);
    public final vyc c = new vyc(0.0f);
    public final vyc d = new vyc(0.0f);
    public final vyc e = new vyc(0.0f);
    public final vyc f = new vyc(0.0f);
    public final vyc g = new vyc(0.0f);

    public gk6(hk6 hk6Var, dk6 dk6Var) {
        this.a = dk6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        vyc vycVar = this.c;
        vyc vycVar2 = this.b;
        if (z) {
            vycVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            vycVar.c = f;
            return;
        }
        vycVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        vycVar.d(f);
    }
}
