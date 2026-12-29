package defpackage;
public final class ag3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ag3(int i, et4 et4Var) {
        this.a = (et4Var.e & 1) != 0;
        this.b = y69.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ag3 ag3Var = (ag3) obj;
        return mr2.a.d(this.b, ag3Var.b).d(this.a, ag3Var.a).f();
    }
}
