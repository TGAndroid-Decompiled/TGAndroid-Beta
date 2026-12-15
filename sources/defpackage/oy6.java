package defpackage;

import j$.util.Objects;
public final class oy6 {
    public final boolean a;
    public final String b;
    public final String c;

    public oy6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oy6.class == obj.getClass()) {
                oy6 oy6Var = (oy6) obj;
                if (this.a == oy6Var.a && Objects.equals(this.b, oy6Var.b) && Objects.equals(this.c, oy6Var.c)) {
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
