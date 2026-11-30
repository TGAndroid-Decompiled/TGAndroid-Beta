package defpackage;

import j$.util.Objects;
public final class py2 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && py2.class == obj.getClass()) {
            py2 py2Var = (py2) obj;
            if (Objects.equals(this.a, py2Var.a) && Objects.equals(this.c, py2Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
