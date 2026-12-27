package defpackage;
public final class up7 {
    public final int a;
    public final int b;

    public up7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof up7)) {
            return false;
        }
        up7 up7Var = (up7) obj;
        if (this.a != up7Var.a || this.b != up7Var.b) {
            return false;
        }
        return true;
    }
}
