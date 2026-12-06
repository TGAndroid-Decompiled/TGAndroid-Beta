package defpackage;
public final class kf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public kf3(or4 or4Var, int i) {
        this.a = (or4Var.e & 1) != 0;
        this.b = ez6.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        kf3 kf3Var = (kf3) obj;
        return kr2.a.c(this.b, kf3Var.b).c(this.a, kf3Var.a).e();
    }
}
