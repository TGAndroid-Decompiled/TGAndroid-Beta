package defpackage;
public final class cc0 extends s43 {
    public final dc0 a;
    public final String b;
    public final String c;
    public final long d;

    public cc0(dc0 dc0Var, String str, String str2, long j) {
        this.a = dc0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s43) {
                cc0 cc0Var = (cc0) ((s43) obj);
                if (this.a.equals(cc0Var.a) && this.b.equals(cc0Var.b) && this.c.equals(cc0Var.c) && this.d == cc0Var.d) {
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
        return jz6.q(sb, this.d, "}");
    }
}
