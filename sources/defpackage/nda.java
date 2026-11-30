package defpackage;
public final class nda {
    public final tda a;
    public final sr b;

    public nda(tda tdaVar, sr srVar) {
        this.a = tdaVar;
        this.b = srVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nda) {
                nda ndaVar = (nda) obj;
                if (!this.a.equals(ndaVar.a) || !this.b.equals(ndaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (u54.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + u54.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
