package defpackage;
public final class ta0 extends i33 {
    public final String a;
    public final String b;
    public final long c;

    public ta0(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i33) {
            ta0 ta0Var = (ta0) ((i33) obj);
            if (this.a.equals(ta0Var.a) && this.b.equals(ta0Var.b) && this.c == ta0Var.c) {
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
        return ny6.p(sb, this.c, "}");
    }
}
