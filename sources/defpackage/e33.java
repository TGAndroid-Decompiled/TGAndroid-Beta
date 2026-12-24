package defpackage;

import j$.util.Objects;
public final class e33 {
    public String a;
    public String b;
    public String c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e33.class == obj.getClass()) {
            e33 e33Var = (e33) obj;
            if (Objects.equals(this.a, e33Var.a) && Objects.equals(this.c, e33Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c);
    }
}
