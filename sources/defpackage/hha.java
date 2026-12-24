package defpackage;
public final class hha {
    public final kha a;
    public final kha b;

    public hha(kha khaVar, kha khaVar2) {
        this.a = khaVar;
        this.b = khaVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hha.class == obj.getClass()) {
                hha hhaVar = (hha) obj;
                if (this.a.equals(hhaVar.a) && this.b.equals(hhaVar.b)) {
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
        kha khaVar = this.a;
        sb.append(khaVar);
        kha khaVar2 = this.b;
        if (khaVar.equals(khaVar2)) {
            str = "";
        } else {
            str = ", " + khaVar2;
        }
        return y50.k(sb, str, "]");
    }
}
