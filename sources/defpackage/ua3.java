package defpackage;
public final class ua3 {
    public final ta3 a;
    public final ta3 b;
    public final double c;

    public ua3(ta3 ta3Var, ta3 ta3Var2, double d) {
        this.a = ta3Var;
        this.b = ta3Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ua3) {
                ua3 ua3Var = (ua3) obj;
                if (this.a != ua3Var.a || this.b != ua3Var.b || Double.compare(this.c, ua3Var.c) != 0) {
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
