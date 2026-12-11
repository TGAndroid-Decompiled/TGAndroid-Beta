package defpackage;
public final class ha0 extends r13 {
    public final String a;
    public final String b;
    public final long c;

    public ha0(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r13) {
            ha0 ha0Var = (ha0) ((r13) obj);
            if (this.a.equals(ha0Var.a) && this.b.equals(ha0Var.b) && this.c == ha0Var.c) {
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
        return xz6.p(sb, this.c, "}");
    }
}
