package defpackage;
public final class cc0 {
    public final String a;
    public final String b;

    public cc0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            i3g.j("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof cc0) {
                cc0 cc0Var = (cc0) obj;
                if (this.a.equals(cc0Var.a) && this.b.equals(cc0Var.b)) {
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
        return h50.k(sb, this.b, "}");
    }
}
