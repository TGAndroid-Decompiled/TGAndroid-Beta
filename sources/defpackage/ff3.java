package defpackage;
public final class ff3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ff3(er4 er4Var, int i) {
        this.a = (er4Var.e & 1) != 0;
        this.b = x07.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ff3 ff3Var = (ff3) obj;
        return gr2.a.c(this.b, ff3Var.b).c(this.a, ff3Var.a).e();
    }
}
