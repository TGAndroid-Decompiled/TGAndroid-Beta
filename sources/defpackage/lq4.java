package defpackage;

import j$.util.Objects;
import java.util.List;
public final class lq4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq4)) {
            return false;
        }
        lq4 lq4Var = (lq4) obj;
        if (Objects.equals(this.a, lq4Var.a) && Objects.equals(this.b, lq4Var.b) && Objects.equals(this.c, lq4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
