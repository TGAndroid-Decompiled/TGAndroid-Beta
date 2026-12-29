package defpackage;
public final class kb0 extends s13 {
    public final lb0 a;
    public final String b;
    public final String c;
    public final long d;

    public kb0(lb0 lb0Var, String str, String str2, long j) {
        this.a = lb0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s13) {
                kb0 kb0Var = (kb0) ((s13) obj);
                if (this.a.equals(kb0Var.a) && this.b.equals(kb0Var.b) && this.c.equals(kb0Var.c) && this.d == kb0Var.d) {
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
        return zt6.r(sb, this.d, "}");
    }
}
