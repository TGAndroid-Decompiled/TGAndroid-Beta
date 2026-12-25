package defpackage;
public final class hga {
    public final kga a;
    public final kga b;

    public hga(kga kgaVar, kga kgaVar2) {
        this.a = kgaVar;
        this.b = kgaVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hga.class == obj.getClass()) {
                hga hgaVar = (hga) obj;
                if (this.a.equals(hgaVar.a) && this.b.equals(hgaVar.b)) {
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
        kga kgaVar = this.a;
        sb.append(kgaVar);
        kga kgaVar2 = this.b;
        if (kgaVar.equals(kgaVar2)) {
            str = "";
        } else {
            str = ", " + kgaVar2;
        }
        return y50.k(sb, str, "]");
    }
}
