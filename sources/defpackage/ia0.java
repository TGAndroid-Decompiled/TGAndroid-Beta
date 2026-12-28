package defpackage;
public final class ia0 extends w03 {
    public final String a;
    public final String b;
    public final String c;

    public ia0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w03) {
            ia0 ia0Var = (ia0) ((w03) obj);
            if (this.a.equals(ia0Var.a) && this.b.equals(ia0Var.b) && this.c.equals(ia0Var.c)) {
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
        return h50.k(sb, this.c, "}");
    }
}
