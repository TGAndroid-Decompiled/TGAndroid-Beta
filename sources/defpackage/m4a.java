package defpackage;
public final class m4a {
    public static final m4a c = new m4a(0, 0);
    public final long a;
    public final long b;

    public m4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m4a.class == obj.getClass()) {
            m4a m4aVar = (m4a) obj;
            if (this.a == m4aVar.a && this.b == m4aVar.b) {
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
        return ny6.p(sb, this.b, "]");
    }
}
