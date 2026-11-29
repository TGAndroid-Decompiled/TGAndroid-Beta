package defpackage;
public final class ne3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ne3(np4 np4Var, int i) {
        this.a = (np4Var.e & 1) != 0;
        this.b = ow6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ne3 ne3Var = (ne3) obj;
        return vq2.a.c(this.b, ne3Var.b).c(this.a, ne3Var.a).e();
    }
}
