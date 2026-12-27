package defpackage;
public final class qb3 {
    public final pb3 a;
    public final pb3 b;
    public final double c;

    public qb3(pb3 pb3Var, pb3 pb3Var2, double d) {
        this.a = pb3Var;
        this.b = pb3Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qb3) {
                qb3 qb3Var = (qb3) obj;
                if (this.a != qb3Var.a || this.b != qb3Var.b || Double.compare(this.c, qb3Var.c) != 0) {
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
