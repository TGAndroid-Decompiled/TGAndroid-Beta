package defpackage;
public final class qd4 implements fl6, jc7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public qd4(int i, dw8 dw8Var, dw8 dw8Var2) {
        this.a = i;
        this.b = dw8Var;
        this.c = dw8Var2;
    }

    @Override
    public final void a(s97 s97Var, int i) {
        ((nc7) this.b).S(s97Var, i, this.a, (kc7) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        cw8 cw8Var = (cw8) obj;
        byte b = this.a;
        cw8Var.f(b);
        cw8Var.B(b, (dw8) this.b, (dw8) this.c);
    }

    public qd4(nc7 nc7Var, int i, kc7 kc7Var) {
        this.b = nc7Var;
        this.a = i;
        this.c = kc7Var;
    }
}
