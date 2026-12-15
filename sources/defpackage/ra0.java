package defpackage;
public final class ra0 extends m23 {
    public final sa0 a;
    public final String b;
    public final String c;
    public final long d;

    public ra0(sa0 sa0Var, String str, String str2, long j) {
        this.a = sa0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m23) {
                ra0 ra0Var = (ra0) ((m23) obj);
                if (this.a.equals(ra0Var.a) && this.b.equals(ra0Var.b) && this.c.equals(ra0Var.c) && this.d == ra0Var.d) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.d;
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.a);
        sb.append(", parameterKey=");
        sb.append(this.b);
        sb.append(", parameterValue=");
        sb.append(this.c);
        sb.append(", templateVersion=");
        return a37.p(sb, this.d, "}");
    }
}
