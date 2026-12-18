package defpackage;
public final class rfa {
    public final ufa a;
    public final ufa b;

    public rfa(ufa ufaVar, ufa ufaVar2) {
        this.a = ufaVar;
        this.b = ufaVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rfa.class == obj.getClass()) {
                rfa rfaVar = (rfa) obj;
                if (this.a.equals(rfaVar.a) && this.b.equals(rfaVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        ufa ufaVar = this.a;
        sb.append(ufaVar);
        ufa ufaVar2 = this.b;
        if (ufaVar.equals(ufaVar2)) {
            str = "";
        } else {
            str = ", " + ufaVar2;
        }
        return y40.k(sb, str, "]");
    }
}
