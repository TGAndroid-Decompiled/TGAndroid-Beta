package defpackage;
public final class aia {
    public final gia a;
    public final dt b;

    public aia(gia giaVar, dt dtVar) {
        this.a = giaVar;
        this.b = dtVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aia) {
                aia aiaVar = (aia) obj;
                if (!this.a.equals(aiaVar.a) || !this.b.equals(aiaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (p84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
