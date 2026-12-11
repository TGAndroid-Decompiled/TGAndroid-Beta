package defpackage;
public final class uh7 {
    public final int a;
    public final int b;

    public uh7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uh7)) {
            return false;
        }
        uh7 uh7Var = (uh7) obj;
        if (this.a != uh7Var.a || this.b != uh7Var.b) {
            return false;
        }
        return true;
    }
}
