package defpackage;
public final class v3a {
    public static final v3a c = new v3a(0, 0);
    public final long a;
    public final long b;

    public v3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v3a.class == obj.getClass()) {
            v3a v3aVar = (v3a) obj;
            if (this.a == v3aVar.a && this.b == v3aVar.b) {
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
        return sw6.q(sb, this.b, "]");
    }
}
