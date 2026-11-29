package defpackage;

import j$.util.Objects;
public final class gu6 {
    public final boolean a;
    public final String b;
    public final String c;

    public gu6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gu6.class == obj.getClass()) {
                gu6 gu6Var = (gu6) obj;
                if (this.a == gu6Var.a && Objects.equals(this.b, gu6Var.b) && Objects.equals(this.c, gu6Var.c)) {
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
