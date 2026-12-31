package defpackage;
public final class hc0 extends sq9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public hc0(String str, String str2, String str3, String str4, long j) {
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
                scg.i("Null variantId");
                throw null;
            }
            scg.i("Null parameterKey");
            throw null;
        }
        scg.i("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof sq9) {
                hc0 hc0Var = (hc0) ((sq9) obj);
                if (this.b.equals(hc0Var.b) && this.c.equals(hc0Var.c) && this.d.equals(hc0Var.d) && this.e.equals(hc0Var.e) && this.f == hc0Var.f) {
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
        return zo6.r(sb, this.f, "}");
    }
}
