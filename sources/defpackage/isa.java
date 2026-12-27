package defpackage;
public final class isa {
    public final osa a;
    public final rt b;

    public isa(osa osaVar, rt rtVar) {
        this.a = osaVar;
        this.b = rtVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof isa) {
                isa isaVar = (isa) obj;
                if (!this.a.equals(isaVar.a) || !this.b.equals(isaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (ec4.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + ec4.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
