package defpackage;
public final class ah7 {
    public final int a;
    public final int b;

    public ah7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ah7)) {
            return false;
        }
        ah7 ah7Var = (ah7) obj;
        if (this.a != ah7Var.a || this.b != ah7Var.b) {
            return false;
        }
        return true;
    }
}
