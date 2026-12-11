package defpackage;
public final class mha {
    public final sha a;
    public final qs b;

    public mha(sha shaVar, qs qsVar) {
        this.a = shaVar;
        this.b = qsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mha) {
                mha mhaVar = (mha) obj;
                if (!this.a.equals(mhaVar.a) || !this.b.equals(mhaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (r74.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + r74.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
