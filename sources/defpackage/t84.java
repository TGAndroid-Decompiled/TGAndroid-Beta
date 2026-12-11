package defpackage;
public final class t84 implements td6, u47 {
    public final byte a;
    public final Object b;
    public final Object c;

    public t84(int i, tn8 tn8Var, tn8 tn8Var2) {
        this.a = i;
        this.b = tn8Var;
        this.c = tn8Var2;
    }

    @Override
    public final void a(d27 d27Var, int i) {
        ((y47) this.b).S(d27Var, i, this.a, (v47) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        sn8 sn8Var = (sn8) obj;
        byte b = this.a;
        sn8Var.i(b);
        sn8Var.A(b, (tn8) this.b, (tn8) this.c);
    }

    public t84(y47 y47Var, int i, v47 v47Var) {
        this.b = y47Var;
        this.a = i;
        this.c = v47Var;
    }
}
