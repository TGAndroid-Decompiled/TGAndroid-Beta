package defpackage;
public final class j93 {
    public final i93 a;
    public final i93 b;
    public final double c;

    public j93(i93 i93Var, i93 i93Var2, double d) {
        this.a = i93Var;
        this.b = i93Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j93) {
                j93 j93Var = (j93) obj;
                if (this.a != j93Var.a || this.b != j93Var.b || Double.compare(this.c, j93Var.c) != 0) {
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
