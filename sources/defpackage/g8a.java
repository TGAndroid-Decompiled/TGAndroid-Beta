package defpackage;
public final class g8a {
    public final long a;
    public final long b;

    public g8a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g8a.class == obj.getClass()) {
            g8a g8aVar = (g8a) obj;
            if (this.a == g8aVar.a && this.b == g8aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
