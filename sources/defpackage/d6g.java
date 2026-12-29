package defpackage;
public final class d6g {
    public final byte a;
    public final long b;

    public d6g(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d6g) {
                d6g d6gVar = (d6g) obj;
                if (this.a == d6gVar.a && this.b == d6gVar.b) {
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
        return zt6.r(sb, this.b, "}");
    }
}
