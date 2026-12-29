package defpackage;
public final class d9a {
    public static final d9a c = new d9a(0, 0);
    public final long a;
    public final long b;

    public d9a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d9a.class == obj.getClass()) {
            d9a d9aVar = (d9a) obj;
            if (this.a == d9aVar.a && this.b == d9aVar.b) {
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
        return zt6.r(sb, this.b, "]");
    }
}
