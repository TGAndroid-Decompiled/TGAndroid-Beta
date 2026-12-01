package defpackage;

import j$.util.Objects;
import java.util.List;
public final class sp4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sp4)) {
            return false;
        }
        sp4 sp4Var = (sp4) obj;
        if (Objects.equals(this.a, sp4Var.a) && Objects.equals(this.b, sp4Var.b) && Objects.equals(this.c, sp4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
