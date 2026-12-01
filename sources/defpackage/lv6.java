package defpackage;

import j$.util.Objects;
public final class lv6 {
    public final boolean a;
    public final String b;
    public final String c;

    public lv6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lv6.class == obj.getClass()) {
                lv6 lv6Var = (lv6) obj;
                if (this.a == lv6Var.a && Objects.equals(this.b, lv6Var.b) && Objects.equals(this.c, lv6Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
