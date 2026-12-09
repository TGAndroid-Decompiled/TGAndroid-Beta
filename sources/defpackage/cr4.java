package defpackage;

import j$.util.Objects;
import java.util.List;
public final class cr4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr4)) {
            return false;
        }
        cr4 cr4Var = (cr4) obj;
        if (Objects.equals(this.a, cr4Var.a) && Objects.equals(this.b, cr4Var.b) && Objects.equals(this.c, cr4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
