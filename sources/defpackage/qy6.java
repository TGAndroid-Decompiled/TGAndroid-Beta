package defpackage;

import j$.util.Objects;
public final class qy6 {
    public final boolean a;
    public final String b;
    public final String c;

    public qy6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qy6.class == obj.getClass()) {
                qy6 qy6Var = (qy6) obj;
                if (this.a == qy6Var.a && Objects.equals(this.b, qy6Var.b) && Objects.equals(this.c, qy6Var.c)) {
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
