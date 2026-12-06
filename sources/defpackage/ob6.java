package defpackage;
public final class ob6 {
    public final lb6 a;
    public final xkc b = new xkc(0.0f);
    public final xkc c = new xkc(0.0f);
    public final xkc d = new xkc(0.0f);
    public final xkc e = new xkc(0.0f);
    public final xkc f = new xkc(0.0f);
    public final xkc g = new xkc(0.0f);

    public ob6(pb6 pb6Var, lb6 lb6Var) {
        this.a = lb6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        xkc xkcVar = this.c;
        xkc xkcVar2 = this.b;
        if (z) {
            xkcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            xkcVar.c = f;
            return;
        }
        xkcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        xkcVar.d(f);
    }
}
