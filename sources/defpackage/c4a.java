package defpackage;
public final class c4a {
    public final long a;
    public final long b;

    public c4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c4a.class == obj.getClass()) {
            c4a c4aVar = (c4a) obj;
            if (this.a == c4aVar.a && this.b == c4aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
