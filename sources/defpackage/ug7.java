package defpackage;
public final class ug7 {
    public final int a;
    public final int b;

    public ug7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ug7)) {
            return false;
        }
        ug7 ug7Var = (ug7) obj;
        if (this.a != ug7Var.a || this.b != ug7Var.b) {
            return false;
        }
        return true;
    }
}
