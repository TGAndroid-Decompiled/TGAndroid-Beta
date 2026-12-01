package defpackage;
public final class v09 implements y27 {
    public final l83 a;
    public final d38 b;
    public final v07 c;
    public final qcf d;
    public final int e;

    public v09(l83 l83Var, jc3 jc3Var) {
        d38 d38Var = new d38(jc3Var, (byte) 22);
        v07 v07Var = new v07();
        qcf qcfVar = new qcf((byte) 17);
        this.a = l83Var;
        this.b = d38Var;
        this.c = v07Var;
        this.d = qcfVar;
        this.e = 1048576;
    }

    @Override
    public final w09 d(jw6 jw6Var) {
        jw6Var.b.getClass();
        return new w09(jw6Var, this.a, this.b, this.c.H(jw6Var), this.d, this.e, null);
    }

    @Override
    public final y27 a() {
        return this;
    }

    @Override
    public final y27 b() {
        return this;
    }

    @Override
    public final y27 c(lof lofVar) {
        return this;
    }
}
