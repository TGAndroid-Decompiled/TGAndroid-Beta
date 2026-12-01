package defpackage;
public final class sea {
    public final yea a;
    public final rr b;

    public sea(yea yeaVar, rr rrVar) {
        this.a = yeaVar;
        this.b = rrVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sea) {
                sea seaVar = (sea) obj;
                if (!this.a.equals(seaVar.a) || !this.b.equals(seaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (p64.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p64.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
