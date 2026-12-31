package defpackage;
public final class f73 {
    public final e73 a;
    public final e73 b;
    public final double c;

    public f73(e73 e73Var, e73 e73Var2, double d) {
        this.a = e73Var;
        this.b = e73Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f73) {
                f73 f73Var = (f73) obj;
                if (this.a != f73Var.a || this.b != f73Var.b || Double.compare(this.c, f73Var.c) != 0) {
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
