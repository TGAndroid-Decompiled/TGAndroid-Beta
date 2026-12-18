package defpackage;
public final class aa0 extends w23 {
    public final String a;
    public final String b;
    public final String c;

    public aa0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w23) {
            aa0 aa0Var = (aa0) ((w23) obj);
            if (this.a.equals(aa0Var.a) && this.b.equals(aa0Var.b) && this.c.equals(aa0Var.c)) {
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
        return y40.k(sb, this.c, "}");
    }
}
