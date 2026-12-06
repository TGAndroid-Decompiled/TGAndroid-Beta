package defpackage;
public final class e6a {
    public static final e6a c = new e6a(0, 0);
    public final long a;
    public final long b;

    public e6a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e6a.class == obj.getClass()) {
            e6a e6aVar = (e6a) obj;
            if (this.a == e6aVar.a && this.b == e6aVar.b) {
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
        return ez6.p(sb, this.b, "]");
    }
}
