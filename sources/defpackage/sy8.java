package defpackage;
public final class sy8 implements r17 {
    public final n83 a;
    public final ez7 b;
    public final oz6 c;
    public final iaf d;
    public final int e;

    public sy8(n83 n83Var, lc3 lc3Var) {
        ez7 ez7Var = new ez7(lc3Var, (byte) 24);
        oz6 oz6Var = new oz6();
        iaf iafVar = new iaf((byte) 17);
        this.a = n83Var;
        this.b = ez7Var;
        this.c = oz6Var;
        this.d = iafVar;
        this.e = 1048576;
    }

    @Override
    public final ty8 d(dv6 dv6Var) {
        dv6Var.b.getClass();
        return new ty8(dv6Var, this.a, this.b, this.c.F(dv6Var), this.d, this.e, null);
    }

    @Override
    public final r17 a() {
        return this;
    }

    @Override
    public final r17 b() {
        return this;
    }

    @Override
    public final r17 c(dmf dmfVar) {
        return this;
    }
}
