package defpackage;
public final class mb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final aj2 f;

    public mb0(String str, String str2, String str3, String str4, int i, aj2 aj2Var) {
        if (str != null) {
            this.a = str;
            if (str2 != null) {
                this.b = str2;
                if (str3 != null) {
                    this.c = str3;
                    if (str4 != null) {
                        this.d = str4;
                        this.e = i;
                        this.f = aj2Var;
                        return;
                    }
                    h7d.j("Null installUuid");
                    throw null;
                }
                h7d.j("Null versionName");
                throw null;
            }
            h7d.j("Null versionCode");
            throw null;
        }
        h7d.j("Null appIdentifier");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mb0) {
            mb0 mb0Var = (mb0) obj;
            if (this.a.equals(mb0Var.a) && this.b.equals(mb0Var.b) && this.c.equals(mb0Var.c) && this.d.equals(mb0Var.d) && this.e == mb0Var.e && this.f == mb0Var.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
