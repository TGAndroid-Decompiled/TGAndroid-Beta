package defpackage;
public final class qa0 extends c23 {
    public final ra0 a;
    public final String b;
    public final String c;
    public final long d;

    public qa0(ra0 ra0Var, String str, String str2, long j) {
        this.a = ra0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof c23) {
                qa0 qa0Var = (qa0) ((c23) obj);
                if (this.a.equals(qa0Var.a) && this.b.equals(qa0Var.b) && this.c.equals(qa0Var.c) && this.d == qa0Var.d) {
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
        return j07.p(sb, this.d, "}");
    }
}
