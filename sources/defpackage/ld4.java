package defpackage;
public final class ld4 implements bl6, qc7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ld4(int i, yw8 yw8Var, yw8 yw8Var2) {
        this.a = i;
        this.b = yw8Var;
        this.c = yw8Var2;
    }

    @Override
    public final void a(z97 z97Var, int i) {
        ((uc7) this.b).S(z97Var, i, this.a, (rc7) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        xw8 xw8Var = (xw8) obj;
        byte b = this.a;
        xw8Var.f(b);
        xw8Var.B(b, (yw8) this.b, (yw8) this.c);
    }

    public ld4(uc7 uc7Var, int i, rc7 rc7Var) {
        this.b = uc7Var;
        this.a = i;
        this.c = rc7Var;
    }
}
