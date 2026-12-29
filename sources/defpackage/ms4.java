package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ms4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms4)) {
            return false;
        }
        ms4 ms4Var = (ms4) obj;
        if (Objects.equals(this.a, ms4Var.a) && Objects.equals(this.b, ms4Var.b) && Objects.equals(this.c, ms4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
