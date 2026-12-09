package defpackage;
public final class sb0 extends wu9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public sb0(String str, String str2, String str3, String str4, long j) {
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
                c9d.i("Null variantId");
                throw null;
            }
            c9d.i("Null parameterKey");
            throw null;
        }
        c9d.i("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof wu9) {
                sb0 sb0Var = (sb0) ((wu9) obj);
                if (this.b.equals(sb0Var.b) && this.c.equals(sb0Var.c) && this.d.equals(sb0Var.d) && this.e.equals(sb0Var.e) && this.f == sb0Var.f) {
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
        return j07.p(sb, this.f, "}");
    }
}
