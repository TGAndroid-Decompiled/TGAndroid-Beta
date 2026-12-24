package defpackage;
public final class mpc implements hc6, gc6 {
    public final hqc a;
    public final fi7 b;
    public final w41 c;
    public final st2 d;

    public mpc(hqc hqcVar, fi7 fi7Var, w41 w41Var, st2 st2Var) {
        this.a = hqcVar;
        this.b = fi7Var;
        this.c = w41Var;
        this.d = st2Var;
    }

    @Override
    public final void a(String str) {
        cn.g3(new vfb(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new bbb(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
