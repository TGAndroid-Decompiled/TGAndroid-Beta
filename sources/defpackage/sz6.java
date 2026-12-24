package defpackage;

import j$.util.Objects;
public final class sz6 {
    public final boolean a;
    public final String b;
    public final String c;

    public sz6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sz6.class == obj.getClass()) {
                sz6 sz6Var = (sz6) obj;
                if (this.a == sz6Var.a && Objects.equals(this.b, sz6Var.b) && Objects.equals(this.c, sz6Var.c)) {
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
