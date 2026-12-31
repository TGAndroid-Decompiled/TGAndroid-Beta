package defpackage;

import j$.util.Objects;
public final class aw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public aw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && aw6.class == obj.getClass()) {
                aw6 aw6Var = (aw6) obj;
                if (this.a == aw6Var.a && Objects.equals(this.b, aw6Var.b) && Objects.equals(this.c, aw6Var.c)) {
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
