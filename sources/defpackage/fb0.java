package defpackage;
public final class fb0 extends d03 {
    public final gb0 a;
    public final String b;
    public final String c;
    public final long d;

    public fb0(gb0 gb0Var, String str, String str2, long j) {
        this.a = gb0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d03) {
                fb0 fb0Var = (fb0) ((d03) obj);
                if (this.a.equals(fb0Var.a) && this.b.equals(fb0Var.b) && this.c.equals(fb0Var.c) && this.d == fb0Var.d) {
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
        return zo6.r(sb, this.d, "}");
    }
}
