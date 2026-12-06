package defpackage;

import j$.util.Objects;
public final class i03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i03.class == obj.getClass()) {
            i03 i03Var = (i03) obj;
            if (Objects.equals(this.a, i03Var.a) && Objects.equals(this.c, i03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
