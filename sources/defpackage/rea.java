package defpackage;
public final class rea {
    public final xea a;
    public final rr b;

    public rea(xea xeaVar, rr rrVar) {
        this.a = xeaVar;
        this.b = rrVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rea) {
                rea reaVar = (rea) obj;
                if (!this.a.equals(reaVar.a) || !this.b.equals(reaVar.b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode();
        return this.b.hashCode() + ((hashCode + (q64.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + q64.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
