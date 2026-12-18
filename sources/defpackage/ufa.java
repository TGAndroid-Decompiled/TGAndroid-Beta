package defpackage;
public final class ufa {
    public static final ufa c = new ufa(0, 0);
    public final long a;
    public final long b;

    public ufa(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ufa.class == obj.getClass()) {
            ufa ufaVar = (ufa) obj;
            if (this.a == ufaVar.a && this.b == ufaVar.b) {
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
        return ny6.p(sb, this.b, "]");
    }
}
