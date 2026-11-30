package defpackage;
public final class m1a {
    public static final m1a c = new m1a(0, 0);
    public final long a;
    public final long b;

    public m1a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1a.class == obj.getClass()) {
            m1a m1aVar = (m1a) obj;
            if (this.a == m1aVar.a && this.b == m1aVar.b) {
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
        return uv6.p(sb, this.b, "]");
    }
}
