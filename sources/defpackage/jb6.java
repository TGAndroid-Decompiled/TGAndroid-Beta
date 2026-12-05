package defpackage;
public final class jb6 {
    public final gb6 a;
    public final qkc b = new qkc(0.0f);
    public final qkc c = new qkc(0.0f);
    public final qkc d = new qkc(0.0f);
    public final qkc e = new qkc(0.0f);
    public final qkc f = new qkc(0.0f);
    public final qkc g = new qkc(0.0f);

    public jb6(kb6 kb6Var, gb6 gb6Var) {
        this.a = gb6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        qkc qkcVar = this.c;
        qkc qkcVar2 = this.b;
        if (z) {
            qkcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            qkcVar.c = f;
            return;
        }
        qkcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        qkcVar.d(f);
    }
}
