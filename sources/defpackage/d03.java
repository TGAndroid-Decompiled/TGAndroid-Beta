package defpackage;

import j$.util.Objects;
public final class d03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d03.class == obj.getClass()) {
            d03 d03Var = (d03) obj;
            if (Objects.equals(this.a, d03Var.a) && Objects.equals(this.c, d03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
