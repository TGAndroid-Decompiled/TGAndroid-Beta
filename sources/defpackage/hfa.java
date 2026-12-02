package defpackage;
public final class hfa {
    public final nfa a;
    public final es b;

    public hfa(nfa nfaVar, es esVar) {
        this.a = nfaVar;
        this.b = esVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hfa) {
                hfa hfaVar = (hfa) obj;
                if (!this.a.equals(hfaVar.a) || !this.b.equals(hfaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (k74.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + k74.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
