package defpackage;
public final class c93 {
    public final b93 a;
    public final b93 b;
    public final double c;

    public c93(b93 b93Var, b93 b93Var2, double d) {
        this.a = b93Var;
        this.b = b93Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c93) {
                c93 c93Var = (c93) obj;
                if (this.a != c93Var.a || this.b != c93Var.b || Double.compare(this.c, c93Var.c) != 0) {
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
