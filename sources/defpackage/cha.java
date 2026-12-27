package defpackage;
public final class cha {
    public static final cha c = new cha(0, 0);
    public final long a;
    public final long b;

    public cha(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cha.class == obj.getClass()) {
            cha chaVar = (cha) obj;
            if (this.a == chaVar.a && this.b == chaVar.b) {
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
        return qz6.q(sb, this.b, "]");
    }
}
