package defpackage;
public final class da0 extends iz2 {
    public final String a;
    public final String b;
    public final String c;

    public da0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iz2) {
            da0 da0Var = (da0) ((iz2) obj);
            if (this.a.equals(da0Var.a) && this.b.equals(da0Var.b) && this.c.equals(da0Var.c)) {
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
        return c50.k(sb, this.c, "}");
    }
}
