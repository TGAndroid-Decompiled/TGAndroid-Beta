package defpackage;
public final class qsa {
    public final wsa a;
    public final tt b;

    public qsa(wsa wsaVar, tt ttVar) {
        this.a = wsaVar;
        this.b = ttVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qsa) {
                qsa qsaVar = (qsa) obj;
                if (!this.a.equals(qsaVar.a) || !this.b.equals(qsaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (lc4.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + lc4.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
