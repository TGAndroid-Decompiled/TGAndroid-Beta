package defpackage;
public final class s90 extends z03 {
    public final t90 a;
    public final String b;
    public final String c;
    public final long d;

    public s90(t90 t90Var, String str, String str2, long j) {
        this.a = t90Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z03) {
                s90 s90Var = (s90) ((z03) obj);
                if (this.a.equals(s90Var.a) && this.b.equals(s90Var.b) && this.c.equals(s90Var.c) && this.d == s90Var.d) {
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
        return sw6.q(sb, this.d, "}");
    }
}
