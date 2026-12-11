package defpackage;
public final class s6a {
    public static final s6a c = new s6a(0, 0);
    public final long a;
    public final long b;

    public s6a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s6a.class == obj.getClass()) {
            s6a s6aVar = (s6a) obj;
            if (this.a == s6aVar.a && this.b == s6aVar.b) {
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
        return xz6.p(sb, this.b, "]");
    }
}
