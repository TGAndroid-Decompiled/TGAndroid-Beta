package defpackage;
public final class ie7 {
    public final int a;
    public final int b;

    public ie7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ie7)) {
            return false;
        }
        ie7 ie7Var = (ie7) obj;
        if (this.a != ie7Var.a || this.b != ie7Var.b) {
            return false;
        }
        return true;
    }
}
