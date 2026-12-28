package defpackage;

import j$.util.Objects;
public final class b03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b03.class == obj.getClass()) {
            b03 b03Var = (b03) obj;
            if (Objects.equals(this.a, b03Var.a) && Objects.equals(this.c, b03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
