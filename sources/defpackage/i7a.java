package defpackage;
public final class i7a {
    public final long a;
    public final long b;

    public i7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i7a.class == obj.getClass()) {
            i7a i7aVar = (i7a) obj;
            if (this.a == i7aVar.a && this.b == i7aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
