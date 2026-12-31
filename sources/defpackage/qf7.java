package defpackage;
public final class qf7 {
    public final int a;
    public final int b;

    public qf7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qf7)) {
            return false;
        }
        qf7 qf7Var = (qf7) obj;
        if (this.a != qf7Var.a || this.b != qf7Var.b) {
            return false;
        }
        return true;
    }
}
