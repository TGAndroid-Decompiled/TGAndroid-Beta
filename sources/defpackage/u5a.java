package defpackage;
public final class u5a {
    public static final u5a c = new u5a(0, 0);
    public final long a;
    public final long b;

    public u5a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u5a.class == obj.getClass()) {
            u5a u5aVar = (u5a) obj;
            if (this.a == u5aVar.a && this.b == u5aVar.b) {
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
        return wx6.q(sb, this.b, "]");
    }
}
