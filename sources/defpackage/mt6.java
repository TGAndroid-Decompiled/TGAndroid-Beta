package defpackage;

import j$.util.Objects;
public final class mt6 {
    public final boolean a;
    public final String b;
    public final String c;

    public mt6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mt6.class == obj.getClass()) {
                mt6 mt6Var = (mt6) obj;
                if (this.a == mt6Var.a && Objects.equals(this.b, mt6Var.b) && Objects.equals(this.c, mt6Var.c)) {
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
