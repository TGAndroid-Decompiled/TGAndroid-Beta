package defpackage;
public final class m84 implements kc6, w37 {
    public final byte a;
    public final Object b;
    public final Object c;

    public m84(int i, pm8 pm8Var, pm8 pm8Var2) {
        this.a = i;
        this.b = pm8Var;
        this.c = pm8Var2;
    }

    @Override
    public final void a(f17 f17Var, int i) {
        ((a47) this.b).S(f17Var, i, this.a, (x37) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        om8 om8Var = (om8) obj;
        byte b = this.a;
        om8Var.h(b);
        om8Var.A(b, (pm8) this.b, (pm8) this.c);
    }

    public m84(a47 a47Var, int i, x37 x37Var) {
        this.b = a47Var;
        this.a = i;
        this.c = x37Var;
    }
}
