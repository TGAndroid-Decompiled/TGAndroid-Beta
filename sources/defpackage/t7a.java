package defpackage;
public final class t7a {
    public final long a;
    public final long b;

    public t7a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t7a.class == obj.getClass()) {
            t7a t7aVar = (t7a) obj;
            if (this.a == t7aVar.a && this.b == t7aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
