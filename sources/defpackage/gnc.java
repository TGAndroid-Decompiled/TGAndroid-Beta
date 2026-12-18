package defpackage;
public final class gnc implements za6, ya6 {
    public final boc a;
    public final ug7 b;
    public final w31 c;
    public final ps2 d;

    public gnc(boc bocVar, ug7 ug7Var, w31 w31Var, ps2 ps2Var) {
        this.a = bocVar;
        this.b = ug7Var;
        this.c = w31Var;
        this.d = ps2Var;
    }

    @Override
    public final void a(String str) {
        cm.f3(new keb(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void j(Exception exc) {
        cm.f3(new r9b(this.a, this.b, this.c, this.d, (byte) 18));
    }
}
