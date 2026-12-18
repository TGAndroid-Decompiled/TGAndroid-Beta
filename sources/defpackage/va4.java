package defpackage;
public final class va4 extends xa4 {
    public final ad1 c;
    public final za4 d;

    public va4(za4 za4Var, long j, ad1 ad1Var) {
        super(j);
        this.d = za4Var;
        this.c = ad1Var;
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
