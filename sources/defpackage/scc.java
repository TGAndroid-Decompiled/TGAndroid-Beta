package defpackage;
public final class scc implements w46, v46 {
    public final ndc a;
    public final pa7 b;
    public final e31 c;
    public final zq2 d;

    public scc(ndc ndcVar, pa7 pa7Var, e31 e31Var, zq2 zq2Var) {
        this.a = ndcVar;
        this.b = pa7Var;
        this.c = e31Var;
        this.d = zq2Var;
    }

    @Override
    public final void a(String str) {
        bm.f3(new q4b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void l(Exception exc) {
        bm.f3(new x0b(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
