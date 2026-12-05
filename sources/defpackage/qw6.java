package defpackage;

import j$.util.Objects;
public final class qw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public qw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qw6.class == obj.getClass()) {
                qw6 qw6Var = (qw6) obj;
                if (this.a == qw6Var.a && Objects.equals(this.b, qw6Var.b) && Objects.equals(this.c, qw6Var.c)) {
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
