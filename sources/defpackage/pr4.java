package defpackage;

import j$.util.Objects;
import java.util.List;
public final class pr4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr4)) {
            return false;
        }
        pr4 pr4Var = (pr4) obj;
        if (Objects.equals(this.a, pr4Var.a) && Objects.equals(this.b, pr4Var.b) && Objects.equals(this.c, pr4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
