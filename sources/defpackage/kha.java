package defpackage;
public final class kha {
    public static final kha c = new kha(0, 0);
    public final long a;
    public final long b;

    public kha(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kha.class == obj.getClass()) {
            kha khaVar = (kha) obj;
            if (this.a == khaVar.a && this.b == khaVar.b) {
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
        return yz6.p(sb, this.b, "]");
    }
}
