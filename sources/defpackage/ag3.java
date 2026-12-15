package defpackage;
public final class ag3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ag3(is4 is4Var, int i) {
        this.a = (is4Var.e & 1) != 0;
        this.b = e37.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ag3 ag3Var = (ag3) obj;
        return as2.a.c(this.b, ag3Var.b).c(this.a, ag3Var.a).e();
    }
}
