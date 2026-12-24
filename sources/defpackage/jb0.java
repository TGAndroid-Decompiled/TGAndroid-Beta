package defpackage;
public final class jb0 {
    public final String a;
    public final String b;

    public jb0(String str, String str2) {
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            hed.e("Null version");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jb0) {
                jb0 jb0Var = (jb0) obj;
                if (this.a.equals(jb0Var.a) && this.b.equals(jb0Var.b)) {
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
        return o40.l(sb, this.b, "}");
    }
}
