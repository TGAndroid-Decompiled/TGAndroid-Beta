package defpackage;
public final class u29 implements c47 {
    public final e93 a;
    public final r58 b;
    public final z17 c;
    public final fff d;
    public final int e;

    public u29(e93 e93Var, cd3 cd3Var) {
        r58 r58Var = new r58(cd3Var, (byte) 21);
        z17 z17Var = new z17();
        fff fffVar = new fff((byte) 17);
        this.a = e93Var;
        this.b = r58Var;
        this.c = z17Var;
        this.d = fffVar;
        this.e = 1048576;
    }

    @Override
    public final v29 d(nx6 nx6Var) {
        nx6Var.b.getClass();
        return new v29(nx6Var, this.a, this.b, this.c.H(nx6Var), this.d, this.e, null);
    }

    @Override
    public final c47 a() {
        return this;
    }

    @Override
    public final c47 b() {
        return this;
    }

    @Override
    public final c47 c(arf arfVar) {
        return this;
    }
}
