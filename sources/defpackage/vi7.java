package defpackage;
public final class vi7 {
    public final int a;
    public final int b;

    public vi7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vi7)) {
            return false;
        }
        vi7 vi7Var = (vi7) obj;
        if (this.a != vi7Var.a || this.b != vi7Var.b) {
            return false;
        }
        return true;
    }
}
