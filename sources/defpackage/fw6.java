package defpackage;

import j$.util.Objects;
public final class fw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public fw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fw6.class == obj.getClass()) {
                fw6 fw6Var = (fw6) obj;
                if (this.a == fw6Var.a && Objects.equals(this.b, fw6Var.b) && Objects.equals(this.c, fw6Var.c)) {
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
