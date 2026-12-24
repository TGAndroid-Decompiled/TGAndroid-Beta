package defpackage;
public final class ab0 extends z33 {
    public final String a;
    public final String b;
    public final String c;

    public ab0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z33) {
            ab0 ab0Var = (ab0) ((z33) obj);
            if (this.a.equals(ab0Var.a) && this.b.equals(ab0Var.b) && this.c.equals(ab0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildIdMappingForArch{arch=");
        sb.append(this.a);
        sb.append(", libraryName=");
        sb.append(this.b);
        sb.append(", buildId=");
        return y50.k(sb, this.c, "}");
    }
}
