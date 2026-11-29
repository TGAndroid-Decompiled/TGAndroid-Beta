package defpackage;
public final class fz9 {
    public l79 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof fz9) {
            fz9 fz9Var = (fz9) obj;
            if (this.b == fz9Var.b && this.a.h == fz9Var.a.h && this.d == fz9Var.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
