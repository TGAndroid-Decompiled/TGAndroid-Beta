package defpackage;

import j$.util.Objects;
public final class ky6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ky6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ky6.class == obj.getClass()) {
                ky6 ky6Var = (ky6) obj;
                if (this.a == ky6Var.a && Objects.equals(this.b, ky6Var.b) && Objects.equals(this.c, ky6Var.c)) {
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
