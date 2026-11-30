package defpackage;

import j$.util.Objects;
public final class ou6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ou6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ou6.class == obj.getClass()) {
                ou6 ou6Var = (ou6) obj;
                if (this.a == ou6Var.a && Objects.equals(this.b, ou6Var.b) && Objects.equals(this.c, ou6Var.c)) {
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
