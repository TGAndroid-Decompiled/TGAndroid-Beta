package defpackage;
public final class ib0 {
    public final String a;
    public final String b;

    public ib0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            t8d.i("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ib0) {
                ib0 ib0Var = (ib0) obj;
                if (this.a.equals(ib0Var.a) && this.b.equals(ib0Var.b)) {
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
        return j10.k(sb, this.b, "}");
    }
}
