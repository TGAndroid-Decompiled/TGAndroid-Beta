package defpackage;
public final class c73 {
    public final b73 a;
    public final b73 b;
    public final double c;

    public c73(b73 b73Var, b73 b73Var2, double d) {
        this.a = b73Var;
        this.b = b73Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c73) {
                c73 c73Var = (c73) obj;
                if (this.a != c73Var.a || this.b != c73Var.b || Double.compare(this.c, c73Var.c) != 0) {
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
