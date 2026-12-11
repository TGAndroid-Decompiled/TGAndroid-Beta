package defpackage;
public final class c7a {
    public final long a;
    public final long b;

    public c7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c7a.class == obj.getClass()) {
            c7a c7aVar = (c7a) obj;
            if (this.a == c7aVar.a && this.b == c7aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
