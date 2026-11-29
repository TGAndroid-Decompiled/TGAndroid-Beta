package defpackage;
public final class b83 {
    public final a83 a;
    public final a83 b;
    public final double c;

    public b83(a83 a83Var, a83 a83Var2, double d) {
        this.a = a83Var;
        this.b = a83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b83) {
                b83 b83Var = (b83) obj;
                if (this.a != b83Var.a || this.b != b83Var.b || Double.compare(this.c, b83Var.c) != 0) {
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
