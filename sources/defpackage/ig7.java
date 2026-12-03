package defpackage;
public final class ig7 {
    public final int a;
    public final int b;

    public ig7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ig7)) {
            return false;
        }
        ig7 ig7Var = (ig7) obj;
        if (this.a != ig7Var.a || this.b != ig7Var.b) {
            return false;
        }
        return true;
    }
}
