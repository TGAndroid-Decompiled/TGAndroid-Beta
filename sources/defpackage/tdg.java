package defpackage;
public final class tdg {
    public final byte a;
    public final long b;

    public tdg(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof tdg) {
                tdg tdgVar = (tdg) obj;
                if (this.a == tdgVar.a && this.b == tdgVar.b) {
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
        return zo6.r(sb, this.b, "}");
    }
}
