package defpackage;
public final class e2a {
    public final long a;
    public final long b;

    public e2a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e2a.class == obj.getClass()) {
            e2a e2aVar = (e2a) obj;
            if (this.a == e2aVar.a && this.b == e2aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
