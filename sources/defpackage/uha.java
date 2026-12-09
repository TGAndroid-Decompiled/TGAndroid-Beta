package defpackage;
public final class uha {
    public final aia a;
    public final qs b;

    public uha(aia aiaVar, qs qsVar) {
        this.a = aiaVar;
        this.b = qsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uha) {
                uha uhaVar = (uha) obj;
                if (!this.a.equals(uhaVar.a) || !this.b.equals(uhaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (s74.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + s74.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
