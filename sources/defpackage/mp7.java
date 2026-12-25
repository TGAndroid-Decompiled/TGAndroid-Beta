package defpackage;
public final class mp7 {
    public final int a;
    public final int b;

    public mp7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mp7)) {
            return false;
        }
        mp7 mp7Var = (mp7) obj;
        if (this.a != mp7Var.a || this.b != mp7Var.b) {
            return false;
        }
        return true;
    }
}
