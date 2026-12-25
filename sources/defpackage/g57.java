package defpackage;

import j$.util.Objects;
public final class g57 {
    public final boolean a;
    public final String b;
    public final String c;

    public g57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g57.class == obj.getClass()) {
                g57 g57Var = (g57) obj;
                if (this.a == g57Var.a && Objects.equals(this.b, g57Var.b) && Objects.equals(this.c, g57Var.c)) {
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
