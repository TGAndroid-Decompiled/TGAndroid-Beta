package defpackage;
public final class tb0 extends ux9 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public tb0(String str, String str2, String str3, String str4, long j) {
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
                hed.e("Null variantId");
                throw null;
            }
            hed.e("Null parameterKey");
            throw null;
        }
        hed.e("Null rolloutId");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ux9) {
                tb0 tb0Var = (tb0) ((ux9) obj);
                if (this.b.equals(tb0Var.b) && this.c.equals(tb0Var.c) && this.d.equals(tb0Var.d) && this.e.equals(tb0Var.e) && this.f == tb0Var.f) {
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
        return j47.p(sb, this.f, "}");
    }
}
