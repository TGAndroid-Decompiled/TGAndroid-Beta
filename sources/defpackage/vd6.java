package defpackage;
public final class vd6 {
    public final sd6 a;
    public final o8f b = new o8f(0.0f);
    public final o8f c = new o8f(0.0f);
    public final o8f d = new o8f(0.0f);
    public final o8f e = new o8f(0.0f);
    public final o8f f = new o8f(0.0f);
    public final o8f g = new o8f(0.0f);

    public vd6(wd6 wd6Var, sd6 sd6Var) {
        this.a = sd6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        o8f o8fVar = this.c;
        o8f o8fVar2 = this.b;
        if (z) {
            o8fVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            o8fVar.c = f;
            return;
        }
        o8fVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        o8fVar.d(f);
    }
}
