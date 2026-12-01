package defpackage;
public final class pf7 {
    public final int a;
    public final int b;

    public pf7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pf7)) {
            return false;
        }
        pf7 pf7Var = (pf7) obj;
        if (this.a != pf7Var.a || this.b != pf7Var.b) {
            return false;
        }
        return true;
    }
}
