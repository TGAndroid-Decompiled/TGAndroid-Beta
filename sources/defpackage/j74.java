package defpackage;
public final class j74 extends l74 {
    public final gc1 c;
    public final n74 d;

    public j74(n74 n74Var, long j, gc1 gc1Var) {
        super(j);
        this.d = n74Var;
        this.c = gc1Var;
    }

    @Override
    public final void run() {
        this.c.C(this.d);
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
