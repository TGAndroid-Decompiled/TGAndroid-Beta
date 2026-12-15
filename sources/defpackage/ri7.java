package defpackage;
public final class ri7 {
    public final int a;
    public final int b;

    public ri7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ri7)) {
            return false;
        }
        ri7 ri7Var = (ri7) obj;
        if (this.a != ri7Var.a || this.b != ri7Var.b) {
            return false;
        }
        return true;
    }
}
