package defpackage;

import j$.util.Objects;
public final class ew6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ew6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ew6.class == obj.getClass()) {
                ew6 ew6Var = (ew6) obj;
                if (this.a == ew6Var.a && Objects.equals(this.b, ew6Var.b) && Objects.equals(this.c, ew6Var.c)) {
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
