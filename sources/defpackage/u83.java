package defpackage;
public final class u83 {
    public final t83 a;
    public final t83 b;
    public final double c;

    public u83(t83 t83Var, t83 t83Var2, double d) {
        this.a = t83Var;
        this.b = t83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u83) {
                u83 u83Var = (u83) obj;
                if (this.a != u83Var.a || this.b != u83Var.b || Double.compare(this.c, u83Var.c) != 0) {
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
