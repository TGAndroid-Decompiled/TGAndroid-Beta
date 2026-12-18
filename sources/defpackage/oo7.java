package defpackage;
public final class oo7 {
    public final int a;
    public final int b;

    public oo7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oo7)) {
            return false;
        }
        oo7 oo7Var = (oo7) obj;
        if (this.a != oo7Var.a || this.b != oo7Var.b) {
            return false;
        }
        return true;
    }
}
