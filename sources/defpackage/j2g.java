package defpackage;
public final class j2g {
    public final byte a;
    public final long b;

    public j2g(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof j2g) {
                j2g j2gVar = (j2g) obj;
                if (this.a == j2gVar.a && this.b == j2gVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.b;
        return ((this.a ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append((int) this.a);
        sb.append(", eventTimestamp=");
        return ss6.r(sb, this.b, "}");
    }
}
