package defpackage;

import j$.util.Objects;
public final class ry2 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ry2.class == obj.getClass()) {
            ry2 ry2Var = (ry2) obj;
            if (Objects.equals(this.a, ry2Var.a) && Objects.equals(this.c, ry2Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
