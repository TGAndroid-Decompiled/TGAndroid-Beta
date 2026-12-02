package defpackage;
public final class s83 {
    public final r83 a;
    public final r83 b;
    public final double c;

    public s83(r83 r83Var, r83 r83Var2, double d) {
        this.a = r83Var;
        this.b = r83Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s83) {
                s83 s83Var = (s83) obj;
                if (this.a != s83Var.a || this.b != s83Var.b || Double.compare(this.c, s83Var.c) != 0) {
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
