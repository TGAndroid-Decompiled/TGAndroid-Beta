package defpackage;
public final class t83 {
    public final s83 a;
    public final s83 b;
    public final double c;

    public t83(s83 s83Var, s83 s83Var2, double d) {
        this.a = s83Var;
        this.b = s83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t83) {
                t83 t83Var = (t83) obj;
                if (this.a != t83Var.a || this.b != t83Var.b || Double.compare(this.c, t83Var.c) != 0) {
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
