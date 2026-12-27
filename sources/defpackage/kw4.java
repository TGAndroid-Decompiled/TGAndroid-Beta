package defpackage;

import j$.util.Objects;
import java.util.List;
public final class kw4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw4)) {
            return false;
        }
        kw4 kw4Var = (kw4) obj;
        if (Objects.equals(this.a, kw4Var.a) && Objects.equals(this.b, kw4Var.b) && Objects.equals(this.c, kw4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
