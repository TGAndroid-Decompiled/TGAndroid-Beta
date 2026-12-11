package defpackage;
public final class nf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public nf3(sr4 sr4Var, int i) {
        this.a = (sr4Var.e & 1) != 0;
        this.b = xz6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        nf3 nf3Var = (nf3) obj;
        return or2.a.c(this.b, nf3Var.b).c(this.a, nf3Var.a).e();
    }
}
