package defpackage;
public final class c3a {
    public static final c3a c = new c3a(0, 0);
    public final long a;
    public final long b;

    public c3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c3a.class == obj.getClass()) {
            c3a c3aVar = (c3a) obj;
            if (this.a == c3aVar.a && this.b == c3aVar.b) {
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
        return zo6.r(sb, this.b, "]");
    }
}
