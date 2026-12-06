package defpackage;
public final class la0 extends x13 {
    public final ma0 a;
    public final String b;
    public final String c;
    public final long d;

    public la0(ma0 ma0Var, String str, String str2, long j) {
        this.a = ma0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof x13) {
                la0 la0Var = (la0) ((x13) obj);
                if (this.a.equals(la0Var.a) && this.b.equals(la0Var.b) && this.c.equals(la0Var.c) && this.d == la0Var.d) {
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
        return ez6.p(sb, this.d, "}");
    }
}
