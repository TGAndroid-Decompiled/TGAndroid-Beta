package defpackage;
public final class je3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public je3(int i, qq4 qq4Var) {
        this.a = (qq4Var.e & 1) != 0;
        this.b = dd8.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        je3 je3Var = (je3) obj;
        return wp2.a.d(this.b, je3Var.b).d(this.a, je3Var.a).f();
    }
}
