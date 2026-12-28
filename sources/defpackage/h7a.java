package defpackage;
public final class h7a {
    public static final h7a c = new h7a(0, 0);
    public final long a;
    public final long b;

    public h7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h7a.class == obj.getClass()) {
            h7a h7aVar = (h7a) obj;
            if (this.a == h7aVar.a && this.b == h7aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.a);
        sb.append(", position=");
        return ss6.r(sb, this.b, "]");
    }
}
