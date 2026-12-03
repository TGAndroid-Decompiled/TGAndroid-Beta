package defpackage;
public final class kg7 {
    public final int a;
    public final int b;

    public kg7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kg7)) {
            return false;
        }
        kg7 kg7Var = (kg7) obj;
        if (this.a != kg7Var.a || this.b != kg7Var.b) {
            return false;
        }
        return true;
    }
}
