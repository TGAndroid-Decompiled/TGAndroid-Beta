package defpackage;
public final class ka0 {
    public final String a;
    public final String b;

    public ka0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            u5d.j("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ka0) {
                ka0 ka0Var = (ka0) obj;
                if (this.a.equals(ka0Var.a) && this.b.equals(ka0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.a);
        sb.append(", version=");
        return m00.k(sb, this.b, "}");
    }
}
