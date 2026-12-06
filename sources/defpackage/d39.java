package defpackage;
public final class d39 implements i47 {
    public final j93 a;
    public final z58 b;
    public final f27 c;
    public final lff d;
    public final int e;

    public d39(j93 j93Var, id3 id3Var) {
        z58 z58Var = new z58(id3Var, (byte) 21);
        f27 f27Var = new f27();
        lff lffVar = new lff((byte) 17);
        this.a = j93Var;
        this.b = z58Var;
        this.c = f27Var;
        this.d = lffVar;
        this.e = 1048576;
    }

    @Override
    public final e39 d(tx6 tx6Var) {
        tx6Var.b.getClass();
        return new e39(tx6Var, this.a, this.b, this.c.H(tx6Var), this.d, this.e, null);
    }

    @Override
    public final i47 a() {
        return this;
    }

    @Override
    public final i47 b() {
        return this;
    }

    @Override
    public final i47 c(grf grfVar) {
        return this;
    }
}
