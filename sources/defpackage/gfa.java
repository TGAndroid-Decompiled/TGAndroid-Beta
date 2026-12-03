package defpackage;
public final class gfa {
    public final mfa a;
    public final es b;

    public gfa(mfa mfaVar, es esVar) {
        this.a = mfaVar;
        this.b = esVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gfa) {
                gfa gfaVar = (gfa) obj;
                if (!this.a.equals(gfaVar.a) || !this.b.equals(gfaVar.b)) {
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
