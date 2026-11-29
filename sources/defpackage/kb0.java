package defpackage;
public final class kb0 extends sp9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public kb0(String str, String str2, String str3, String str4, long j) {
        if (str != null) {
            this.b = str;
            if (str2 != null) {
                this.c = str2;
                this.d = str3;
                if (str4 != null) {
                    this.e = str4;
                    this.f = j;
                    return;
                }
                w3d.j("Null variantId");
                throw null;
            }
            w3d.j("Null parameterKey");
            throw null;
        }
        w3d.j("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof sp9) {
                kb0 kb0Var = (kb0) ((sp9) obj);
                if (this.b.equals(kb0Var.b) && this.c.equals(kb0Var.c) && this.d.equals(kb0Var.d) && this.e.equals(kb0Var.e) && this.f == kb0Var.f) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f;
        return ((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return ow6.p(sb, this.f, "}");
    }
}
