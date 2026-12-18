package defpackage;
public final class cb0 extends r33 {
    public final db0 a;
    public final String b;
    public final String c;
    public final long d;

    public cb0(db0 db0Var, String str, String str2, long j) {
        this.a = db0Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof r33) {
                cb0 cb0Var = (cb0) ((r33) obj);
                if (this.a.equals(cb0Var.a) && this.b.equals(cb0Var.b) && this.c.equals(cb0Var.c) && this.d == cb0Var.d) {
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
        return ny6.p(sb, this.d, "}");
    }
}
