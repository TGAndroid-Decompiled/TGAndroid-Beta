package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ar4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar4)) {
            return false;
        }
        ar4 ar4Var = (ar4) obj;
        if (Objects.equals(this.a, ar4Var.a) && Objects.equals(this.b, ar4Var.b) && Objects.equals(this.c, ar4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
