package defpackage;
public final class g4a {
    public final long a;
    public final long b;

    public g4a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g4a.class == obj.getClass()) {
            g4a g4aVar = (g4a) obj;
            if (this.a == g4aVar.a && this.b == g4aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
