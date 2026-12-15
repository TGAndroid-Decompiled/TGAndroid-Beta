package defpackage;
public final class ui7 {
    public final int a;
    public final int b;

    public ui7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ui7)) {
            return false;
        }
        ui7 ui7Var = (ui7) obj;
        if (this.a != ui7Var.a || this.b != ui7Var.b) {
            return false;
        }
        return true;
    }
}
