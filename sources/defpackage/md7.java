package defpackage;
public final class md7 {
    public final int a;
    public final int b;

    public md7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof md7)) {
            return false;
        }
        md7 md7Var = (md7) obj;
        if (this.a != md7Var.a || this.b != md7Var.b) {
            return false;
        }
        return true;
    }
}
