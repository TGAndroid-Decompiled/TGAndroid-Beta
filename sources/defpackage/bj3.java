package defpackage;
public final class bj3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public bj3(int i, gx4 gx4Var) {
        this.a = (gx4Var.e & 1) != 0;
        this.b = hd9.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        bj3 bj3Var = (bj3) obj;
        return gu2.a.d(this.b, bj3Var.b).d(this.a, bj3Var.a).f();
    }
}
