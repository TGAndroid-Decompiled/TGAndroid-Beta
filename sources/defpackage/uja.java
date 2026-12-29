package defpackage;
public final class uja {
    public final aka a;
    public final dt b;

    public uja(aka akaVar, dt dtVar) {
        this.a = akaVar;
        this.b = dtVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uja) {
                uja ujaVar = (uja) obj;
                if (!this.a.equals(ujaVar.a) || !this.b.equals(ujaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (q84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + q84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
