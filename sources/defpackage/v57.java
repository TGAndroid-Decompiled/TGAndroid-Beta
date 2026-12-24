package defpackage;

import j$.util.Objects;
public final class v57 {
    public final boolean a;
    public final String b;
    public final String c;

    public v57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v57.class == obj.getClass()) {
                v57 v57Var = (v57) obj;
                if (this.a == v57Var.a && Objects.equals(this.b, v57Var.b) && Objects.equals(this.c, v57Var.c)) {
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
