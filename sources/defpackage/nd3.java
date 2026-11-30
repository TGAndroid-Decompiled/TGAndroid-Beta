package defpackage;
public final class nd3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public nd3(ip4 ip4Var, int i) {
        this.a = (ip4Var.e & 1) != 0;
        this.b = uv6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        nd3 nd3Var = (nd3) obj;
        return yp2.a.c(this.b, nd3Var.b).c(this.a, nd3Var.a).e();
    }
}
