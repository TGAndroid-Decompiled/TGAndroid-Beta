package defpackage;

import j$.util.Objects;
public final class mv6 {
    public final boolean a;
    public final String b;
    public final String c;

    public mv6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mv6.class == obj.getClass()) {
                mv6 mv6Var = (mv6) obj;
                if (this.a == mv6Var.a && Objects.equals(this.b, mv6Var.b) && Objects.equals(this.c, mv6Var.c)) {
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
