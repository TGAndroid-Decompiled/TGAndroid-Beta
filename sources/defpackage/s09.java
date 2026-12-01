package defpackage;
public final class s09 implements x27 {
    public final l83 a;
    public final a38 b;
    public final u07 c;
    public final ncf d;
    public final int e;

    public s09(l83 l83Var, jc3 jc3Var) {
        a38 a38Var = new a38(jc3Var, (byte) 22);
        u07 u07Var = new u07();
        ncf ncfVar = new ncf((byte) 17);
        this.a = l83Var;
        this.b = a38Var;
        this.c = u07Var;
        this.d = ncfVar;
        this.e = 1048576;
    }

    @Override
    public final t09 d(iw6 iw6Var) {
        iw6Var.b.getClass();
        return new t09(iw6Var, this.a, this.b, this.c.H(iw6Var), this.d, this.e, null);
    }

    @Override
    public final x27 a() {
        return this;
    }

    @Override
    public final x27 b() {
        return this;
    }

    @Override
    public final x27 c(iof iofVar) {
        return this;
    }
}
