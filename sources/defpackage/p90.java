package defpackage;
public final class p90 extends p13 {
    public final String a;
    public final String b;
    public final String c;

    public p90(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p13) {
            p90 p90Var = (p90) ((p13) obj);
            if (this.a.equals(p90Var.a) && this.b.equals(p90Var.b) && this.c.equals(p90Var.c)) {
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
        return o40.l(sb, this.c, "}");
    }
}
