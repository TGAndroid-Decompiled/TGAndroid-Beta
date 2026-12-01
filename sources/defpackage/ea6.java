package defpackage;
public final class ea6 {
    public final ba6 a;
    public final dic b = new dic(0.0f);
    public final dic c = new dic(0.0f);
    public final dic d = new dic(0.0f);
    public final dic e = new dic(0.0f);
    public final dic f = new dic(0.0f);
    public final dic g = new dic(0.0f);

    public ea6(fa6 fa6Var, ba6 ba6Var) {
        this.a = ba6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        dic dicVar = this.c;
        dic dicVar2 = this.b;
        if (z) {
            dicVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            dicVar.c = f;
            return;
        }
        dicVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        dicVar.d(f);
    }
}
