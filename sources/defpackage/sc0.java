package defpackage;
public final class sc0 {
    public final String a;
    public final String b;

    public sc0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            yaf.i("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof sc0) {
                sc0 sc0Var = (sc0) obj;
                if (this.a.equals(sc0Var.a) && this.b.equals(sc0Var.b)) {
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
        return w50.k(sb, this.b, "}");
    }
}
