package defpackage;
public final class kga {
    public static final kga c = new kga(0, 0);
    public final long a;
    public final long b;

    public kga(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kga.class == obj.getClass()) {
            kga kgaVar = (kga) obj;
            if (this.a == kgaVar.a && this.b == kgaVar.b) {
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
        return jz6.q(sb, this.b, "]");
    }
}
