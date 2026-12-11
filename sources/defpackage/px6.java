package defpackage;

import j$.util.Objects;
public final class px6 {
    public final boolean a;
    public final String b;
    public final String c;

    public px6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && px6.class == obj.getClass()) {
                px6 px6Var = (px6) obj;
                if (this.a == px6Var.a && Objects.equals(this.b, px6Var.b) && Objects.equals(this.c, px6Var.c)) {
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
