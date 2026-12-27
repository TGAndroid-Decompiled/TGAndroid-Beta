package defpackage;

import j$.util.Objects;
public final class o57 {
    public final boolean a;
    public final String b;
    public final String c;

    public o57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && o57.class == obj.getClass()) {
                o57 o57Var = (o57) obj;
                if (this.a == o57Var.a && Objects.equals(this.b, o57Var.b) && Objects.equals(this.c, o57Var.c)) {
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
