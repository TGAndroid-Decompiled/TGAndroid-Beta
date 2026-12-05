package defpackage;
public final class ef3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ef3(mr4 mr4Var, int i) {
        this.a = (mr4Var.e & 1) != 0;
        this.b = wx6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ef3 ef3Var = (ef3) obj;
        return gr2.a.c(this.b, ef3Var.b).c(this.a, ef3Var.a).e();
    }
}
