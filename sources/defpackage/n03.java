package defpackage;

import j$.util.Objects;
public final class n03 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n03.class == obj.getClass()) {
            n03 n03Var = (n03) obj;
            if (Objects.equals(this.a, n03Var.a) && Objects.equals(this.c, n03Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
