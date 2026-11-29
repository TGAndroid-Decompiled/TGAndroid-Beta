package defpackage;
public final class nca {
    public final tca a;
    public final ss b;

    public nca(tca tcaVar, ss ssVar) {
        this.a = tcaVar;
        this.b = ssVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nca) {
                nca ncaVar = (nca) obj;
                if (!this.a.equals(ncaVar.a) || !this.b.equals(ncaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (n64.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + n64.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
