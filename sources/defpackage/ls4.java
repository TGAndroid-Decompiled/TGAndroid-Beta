package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ls4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls4)) {
            return false;
        }
        ls4 ls4Var = (ls4) obj;
        if (Objects.equals(this.a, ls4Var.a) && Objects.equals(this.b, ls4Var.b) && Objects.equals(this.c, ls4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
