package defpackage;
public final class q8e implements zb6, yb6 {
    public final l9e a;
    public final vh7 b;
    public final q41 c;
    public final kt2 d;

    public q8e(l9e l9eVar, vh7 vh7Var, q41 q41Var, kt2 kt2Var) {
        this.a = l9eVar;
        this.b = vh7Var;
        this.c = q41Var;
        this.d = kt2Var;
    }

    @Override
    public final void a(String str) {
        an.h3(new pfb(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void n(Exception exc) {
        an.h3(new nbb(this.a, this.b, this.c, this.d, (byte) 18));
    }
}
