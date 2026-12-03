package defpackage;
public final class m19 implements q37 {
    public final e93 a;
    public final h48 b;
    public final n17 c;
    public final qdf d;
    public final int e;

    public m19(e93 e93Var, cd3 cd3Var) {
        h48 h48Var = new h48(cd3Var, (byte) 21);
        n17 n17Var = new n17();
        qdf qdfVar = new qdf((byte) 17);
        this.a = e93Var;
        this.b = h48Var;
        this.c = n17Var;
        this.d = qdfVar;
        this.e = 1048576;
    }

    @Override
    public final n19 d(bx6 bx6Var) {
        bx6Var.b.getClass();
        return new n19(bx6Var, this.a, this.b, this.c.H(bx6Var), this.d, this.e, null);
    }

    @Override
    public final q37 a() {
        return this;
    }

    @Override
    public final q37 b() {
        return this;
    }

    @Override
    public final q37 c(lpf lpfVar) {
        return this;
    }
}
