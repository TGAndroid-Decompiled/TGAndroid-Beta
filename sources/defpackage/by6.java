package defpackage;

import j$.util.Objects;
public final class by6 {
    public final boolean a;
    public final String b;
    public final String c;

    public by6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && by6.class == obj.getClass()) {
                by6 by6Var = (by6) obj;
                if (this.a == by6Var.a && Objects.equals(this.b, by6Var.b) && Objects.equals(this.c, by6Var.c)) {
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
