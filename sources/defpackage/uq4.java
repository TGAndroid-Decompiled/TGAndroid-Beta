package defpackage;

import j$.util.Objects;
import java.util.List;
public final class uq4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq4)) {
            return false;
        }
        uq4 uq4Var = (uq4) obj;
        if (Objects.equals(this.a, uq4Var.a) && Objects.equals(this.b, uq4Var.b) && Objects.equals(this.c, uq4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
