package defpackage;
public final class j90 extends q03 {
    public final String a;
    public final String b;
    public final long c;

    public j90(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q03) {
            j90 j90Var = (j90) ((q03) obj);
            if (this.a.equals(j90Var.a) && this.b.equals(j90Var.b) && this.c == j90Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.c;
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", address=");
        return sw6.q(sb, this.c, "}");
    }
}
