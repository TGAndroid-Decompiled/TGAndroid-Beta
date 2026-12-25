package defpackage;

import j$.util.Objects;
public final class c33 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c33.class == obj.getClass()) {
            c33 c33Var = (c33) obj;
            if (Objects.equals(this.a, c33Var.a) && Objects.equals(this.c, c33Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
