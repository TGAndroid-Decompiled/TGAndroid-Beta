package defpackage;
public final class s3a {
    public static final s3a c = new s3a(0, 0);
    public final long a;
    public final long b;

    public s3a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s3a.class == obj.getClass()) {
            s3a s3aVar = (s3a) obj;
            if (this.a == s3aVar.a && this.b == s3aVar.b) {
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
        return rw6.q(sb, this.b, "]");
    }
}
