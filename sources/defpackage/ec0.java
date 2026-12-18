package defpackage;
public final class ec0 extends x2a {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public ec0(String str, String str2, String str3, String str4, long j) {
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
                ild.c("Null variantId");
                throw null;
            }
            ild.c("Null parameterKey");
            throw null;
        }
        ild.c("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof x2a) {
                ec0 ec0Var = (ec0) ((x2a) obj);
                if (this.b.equals(ec0Var.b) && this.c.equals(ec0Var.c) && this.d.equals(ec0Var.d) && this.e.equals(ec0Var.e) && this.f == ec0Var.f) {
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
        return ny6.p(sb, this.f, "}");
    }
}
