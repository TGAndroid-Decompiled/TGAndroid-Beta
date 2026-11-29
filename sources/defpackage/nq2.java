package defpackage;
public final class nq2 extends pq2 {
    public final byte f;
    public final rq2 h;

    public nq2(rq2 rq2Var, byte b) {
        super(rq2Var);
        this.f = b;
        this.h = rq2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        rq2 rq2Var = this.h;
        switch (b) {
            case 0:
                return rq2Var.g(i);
            case 1:
                return new qq2(rq2Var, i);
            default:
                return rq2Var.l(i);
        }
    }
}
