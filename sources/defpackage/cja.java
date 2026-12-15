package defpackage;
public final class cja {
    public final ija a;
    public final rs b;

    public cja(ija ijaVar, rs rsVar) {
        this.a = ijaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cja) {
                cja cjaVar = (cja) obj;
                if (!this.a.equals(cjaVar.a) || !this.b.equals(cjaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (i84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + i84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
