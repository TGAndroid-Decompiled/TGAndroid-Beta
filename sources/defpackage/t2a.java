package defpackage;
public final class t2a {
    public static final t2a c = new t2a(0, 0);
    public final long a;
    public final long b;

    public t2a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t2a.class == obj.getClass()) {
            t2a t2aVar = (t2a) obj;
            if (this.a == t2aVar.a && this.b == t2aVar.b) {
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
        return uv6.q(sb, this.b, "]");
    }
}
