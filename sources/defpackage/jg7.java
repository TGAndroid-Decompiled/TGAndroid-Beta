package defpackage;
public final class jg7 {
    public final int a;
    public final int b;

    public jg7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jg7)) {
            return false;
        }
        jg7 jg7Var = (jg7) obj;
        if (this.a != jg7Var.a || this.b != jg7Var.b) {
            return false;
        }
        return true;
    }
}
