package defpackage;
public final class ia0 extends b13 {
    public final ja0 a;
    public final String b;
    public final String c;
    public final long d;

    public ia0(ja0 ja0Var, String str, String str2, long j) {
        this.a = ja0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b13) {
                ia0 ia0Var = (ia0) ((b13) obj);
                if (this.a.equals(ia0Var.a) && this.b.equals(ia0Var.b) && this.c.equals(ia0Var.c) && this.d == ia0Var.d) {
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
        return ow6.p(sb, this.d, "}");
    }
}
