package defpackage;
public final class oe7 {
    public final int a;
    public final int b;

    public oe7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oe7)) {
            return false;
        }
        oe7 oe7Var = (oe7) obj;
        if (this.a != oe7Var.a || this.b != oe7Var.b) {
            return false;
        }
        return true;
    }
}
