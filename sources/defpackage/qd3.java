package defpackage;
public final class qd3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public qd3(np4 np4Var, int i) {
        this.a = (np4Var.e & 1) != 0;
        this.b = uv6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        qd3 qd3Var = (qd3) obj;
        return zp2.a.c(this.b, qd3Var.b).c(this.a, qd3Var.a).e();
    }
}
