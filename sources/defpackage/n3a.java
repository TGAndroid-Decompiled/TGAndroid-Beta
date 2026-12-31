package defpackage;
public final class n3a {
    public final long a;
    public final long b;

    public n3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n3a.class == obj.getClass()) {
            n3a n3aVar = (n3a) obj;
            if (this.a == n3aVar.a && this.b == n3aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
