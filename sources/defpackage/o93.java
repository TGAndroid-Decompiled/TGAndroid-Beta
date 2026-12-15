package defpackage;
public final class o93 {
    public final n93 a;
    public final n93 b;
    public final double c;

    public o93(n93 n93Var, n93 n93Var2, double d) {
        this.a = n93Var;
        this.b = n93Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o93) {
                o93 o93Var = (o93) obj;
                if (this.a != o93Var.a || this.b != o93Var.b || Double.compare(this.c, o93Var.c) != 0) {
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
