package defpackage;
public final class rb0 extends d43 {
    public final String a;
    public final String b;
    public final long c;

    public rb0(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d43) {
            rb0 rb0Var = (rb0) ((d43) obj);
            if (this.a.equals(rb0Var.a) && this.b.equals(rb0Var.b) && this.c == rb0Var.c) {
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
        return qz6.q(sb, this.c, "}");
    }
}
