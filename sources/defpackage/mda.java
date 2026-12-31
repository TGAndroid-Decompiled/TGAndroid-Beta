package defpackage;
public final class mda {
    public final sda a;
    public final ft b;

    public mda(sda sdaVar, ft ftVar) {
        this.a = sdaVar;
        this.b = ftVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mda) {
                mda mdaVar = (mda) obj;
                if (!this.a.equals(mdaVar.a) || !this.b.equals(mdaVar.b)) {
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
