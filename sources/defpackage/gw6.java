package defpackage;

import j$.util.Objects;
public final class gw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public gw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gw6.class == obj.getClass()) {
                gw6 gw6Var = (gw6) obj;
                if (this.a == gw6Var.a && Objects.equals(this.b, gw6Var.b) && Objects.equals(this.c, gw6Var.c)) {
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
