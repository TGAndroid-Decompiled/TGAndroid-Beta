package defpackage;
public final class d90 extends x03 {
    public final String a;
    public final String b;
    public final String c;

    public d90(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x03) {
            d90 d90Var = (d90) ((x03) obj);
            if (this.a.equals(d90Var.a) && this.b.equals(d90Var.b) && this.c.equals(d90Var.c)) {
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
        return z00.k(sb, this.c, "}");
    }
}
