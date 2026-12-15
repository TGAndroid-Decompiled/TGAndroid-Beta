package defpackage;
public final class c8a {
    public static final c8a c = new c8a(0, 0);
    public final long a;
    public final long b;

    public c8a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c8a.class == obj.getClass()) {
            c8a c8aVar = (c8a) obj;
            if (this.a == c8aVar.a && this.b == c8aVar.b) {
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
        return g37.p(sb, this.b, "]");
    }
}
