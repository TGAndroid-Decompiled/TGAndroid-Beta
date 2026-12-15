package defpackage;
public final class aja {
    public final gja a;
    public final rs b;

    public aja(gja gjaVar, rs rsVar) {
        this.a = gjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aja) {
                aja ajaVar = (aja) obj;
                if (!this.a.equals(ajaVar.a) || !this.b.equals(ajaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (i84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + i84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
