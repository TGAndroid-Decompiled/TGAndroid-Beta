package defpackage;
public final class ui3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public ui3(int i, cx4 cx4Var) {
        this.a = (cx4Var.e & 1) != 0;
        this.b = de9.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        ui3 ui3Var = (ui3) obj;
        return au2.a.d(this.b, ui3Var.b).d(this.a, ui3Var.a).f();
    }
}
