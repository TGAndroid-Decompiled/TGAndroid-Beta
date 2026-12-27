package defpackage;
public final class cd0 extends f4a {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public cd0(String str, String str2, String str3, String str4, long j) {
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
                yaf.i("Null variantId");
                throw null;
            }
            yaf.i("Null parameterKey");
            throw null;
        }
        yaf.i("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof f4a) {
                cd0 cd0Var = (cd0) ((f4a) obj);
                if (this.b.equals(cd0Var.b) && this.c.equals(cd0Var.c) && this.d.equals(cd0Var.d) && this.e.equals(cd0Var.e) && this.f == cd0Var.f) {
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
        return qz6.q(sb, this.f, "}");
    }
}
