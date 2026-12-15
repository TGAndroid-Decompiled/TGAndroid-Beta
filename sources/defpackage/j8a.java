package defpackage;
public final class j8a {
    public final long a;
    public final long b;

    public j8a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j8a.class == obj.getClass()) {
            j8a j8aVar = (j8a) obj;
            if (this.a == j8aVar.a && this.b == j8aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
