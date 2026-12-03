package defpackage;
public final class v4a {
    public final long a;
    public final long b;

    public v4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v4a.class == obj.getClass()) {
            v4a v4aVar = (v4a) obj;
            if (this.a == v4aVar.a && this.b == v4aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
