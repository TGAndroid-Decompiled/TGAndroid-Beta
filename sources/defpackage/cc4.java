package defpackage;
public final class cc4 extends ec4 {
    public final zd1 c;
    public final gc4 d;

    public cc4(gc4 gc4Var, long j, zd1 zd1Var) {
        super(j);
        this.d = gc4Var;
        this.c = zd1Var;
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
