package defpackage;
public final class lnc implements za6, ya6 {
    public final boc a;
    public final ug7 b;
    public final long c;
    public final int d;

    public lnc(boc bocVar, ug7 ug7Var, long j, int i) {
        this.a = bocVar;
        this.b = ug7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        cm.f3(new hnc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void j(Exception exc) {
        cm.f3(new zj7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
