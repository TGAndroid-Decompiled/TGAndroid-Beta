package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ow4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow4)) {
            return false;
        }
        ow4 ow4Var = (ow4) obj;
        if (Objects.equals(this.a, ow4Var.a) && Objects.equals(this.b, ow4Var.b) && Objects.equals(this.c, ow4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
