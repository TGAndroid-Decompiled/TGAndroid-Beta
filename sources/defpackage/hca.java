package defpackage;
public final class hca {
    public final nca a;
    public final sr b;

    public hca(nca ncaVar, sr srVar) {
        this.a = ncaVar;
        this.b = srVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hca) {
                hca hcaVar = (hca) obj;
                if (!this.a.equals(hcaVar.a) || !this.b.equals(hcaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (s54.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + s54.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
