package defpackage;
public final class sbc implements l36, k36 {
    public final ncc a;
    public final e97 b;
    public final u21 c;
    public final qq2 d;

    public sbc(ncc nccVar, e97 e97Var, u21 u21Var, qq2 qq2Var) {
        this.a = nccVar;
        this.b = e97Var;
        this.c = u21Var;
        this.d = qq2Var;
    }

    @Override
    public final void a(String str) {
        pl.e3(new y3b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new qza(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
