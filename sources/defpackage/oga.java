package defpackage;
public final class oga {
    public final uga a;
    public final fs b;

    public oga(uga ugaVar, fs fsVar) {
        this.a = ugaVar;
        this.b = fsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oga) {
                oga ogaVar = (oga) obj;
                if (!this.a.equals(ogaVar.a) || !this.b.equals(ogaVar.b)) {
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
