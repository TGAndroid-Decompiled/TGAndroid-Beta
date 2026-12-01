package defpackage;
public final class oea {
    public final uea a;
    public final rr b;

    public oea(uea ueaVar, rr rrVar) {
        this.a = ueaVar;
        this.b = rrVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oea) {
                oea oeaVar = (oea) obj;
                if (!this.a.equals(oeaVar.a) || !this.b.equals(oeaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (p64.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + p64.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
