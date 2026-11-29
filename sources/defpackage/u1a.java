package defpackage;
public final class u1a {
    public static final u1a c = new u1a(0, 0);
    public final long a;
    public final long b;

    public u1a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u1a.class == obj.getClass()) {
            u1a u1aVar = (u1a) obj;
            if (this.a == u1aVar.a && this.b == u1aVar.b) {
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
        return ow6.p(sb, this.b, "]");
    }
}
