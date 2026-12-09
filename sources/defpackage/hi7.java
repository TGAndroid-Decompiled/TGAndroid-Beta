package defpackage;
public final class hi7 {
    public final int a;
    public final int b;

    public hi7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hi7)) {
            return false;
        }
        hi7 hi7Var = (hi7) obj;
        if (this.a != hi7Var.a || this.b != hi7Var.b) {
            return false;
        }
        return true;
    }
}
