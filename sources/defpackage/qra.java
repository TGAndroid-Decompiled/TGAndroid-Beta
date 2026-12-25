package defpackage;
public final class qra {
    public final wra a;
    public final tt b;

    public qra(wra wraVar, tt ttVar) {
        this.a = wraVar;
        this.b = ttVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qra) {
                qra qraVar = (qra) obj;
                if (!this.a.equals(qraVar.a) || !this.b.equals(qraVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (jc4.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + jc4.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
