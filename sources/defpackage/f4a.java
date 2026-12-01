package defpackage;
public final class f4a {
    public final long a;
    public final long b;

    public f4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f4a.class == obj.getClass()) {
            f4a f4aVar = (f4a) obj;
            if (this.a == f4aVar.a && this.b == f4aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
