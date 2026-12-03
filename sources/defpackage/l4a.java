package defpackage;
public final class l4a {
    public static final l4a c = new l4a(0, 0);
    public final long a;
    public final long b;

    public l4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l4a.class == obj.getClass()) {
            l4a l4aVar = (l4a) obj;
            if (this.a == l4aVar.a && this.b == l4aVar.b) {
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
        return my6.p(sb, this.b, "]");
    }
}
