package defpackage;

import j$.util.Objects;
public final class k03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k03.class == obj.getClass()) {
            k03 k03Var = (k03) obj;
            if (Objects.equals(this.a, k03Var.a) && Objects.equals(this.c, k03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
