package defpackage;
public final class ab0 {
    public final String a;
    public final String b;

    public ab0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            w3d.j("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ab0) {
                ab0 ab0Var = (ab0) obj;
                if (this.a.equals(ab0Var.a) && this.b.equals(ab0Var.b)) {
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
        return b10.k(sb, this.b, "}");
    }
}
