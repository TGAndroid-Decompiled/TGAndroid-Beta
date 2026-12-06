package defpackage;
public final class q84 implements pc6, c47 {
    public final byte a;
    public final Object b;
    public final Object c;

    public q84(int i, wm8 wm8Var, wm8 wm8Var2) {
        this.a = i;
        this.b = wm8Var;
        this.c = wm8Var2;
    }

    @Override
    public final void a(l17 l17Var, int i) {
        ((g47) this.b).S(l17Var, i, this.a, (d47) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        vm8 vm8Var = (vm8) obj;
        byte b = this.a;
        vm8Var.i(b);
        vm8Var.A(b, (wm8) this.b, (wm8) this.c);
    }

    public q84(g47 g47Var, int i, d47 d47Var) {
        this.b = g47Var;
        this.a = i;
        this.c = d47Var;
    }
}
