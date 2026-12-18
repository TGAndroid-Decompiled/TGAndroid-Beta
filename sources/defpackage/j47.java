package defpackage;

import j$.util.Objects;
public final class j47 {
    public final boolean a;
    public final String b;
    public final String c;

    public j47(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j47.class == obj.getClass()) {
                j47 j47Var = (j47) obj;
                if (this.a == j47Var.a && Objects.equals(this.b, j47Var.b) && Objects.equals(this.c, j47Var.c)) {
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
