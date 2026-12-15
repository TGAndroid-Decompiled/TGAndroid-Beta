package defpackage;

import j$.util.Objects;
public final class ny6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ny6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ny6.class == obj.getClass()) {
                ny6 ny6Var = (ny6) obj;
                if (this.a == ny6Var.a && Objects.equals(this.b, ny6Var.b) && Objects.equals(this.c, ny6Var.c)) {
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
