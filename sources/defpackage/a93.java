package defpackage;
public final class a93 {
    public final z83 a;
    public final z83 b;
    public final double c;

    public a93(z83 z83Var, z83 z83Var2, double d) {
        this.a = z83Var;
        this.b = z83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a93) {
                a93 a93Var = (a93) obj;
                if (this.a != a93Var.a || this.b != a93Var.b || Double.compare(this.c, a93Var.c) != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        long doubleToLongBits = Double.doubleToLongBits(this.c);
        return ((hashCode + (this.a.hashCode() * 31)) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }
}
