package defpackage;
public final class q80 extends e03 {
    public final String a;
    public final String b;
    public final String c;

    public q80(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e03) {
            q80 q80Var = (q80) ((e03) obj);
            if (this.a.equals(q80Var.a) && this.b.equals(q80Var.b) && this.c.equals(q80Var.c)) {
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
        return m00.k(sb, this.c, "}");
    }
}
