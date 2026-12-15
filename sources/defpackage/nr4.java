package defpackage;

import j$.util.Objects;
import java.util.List;
public final class nr4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr4)) {
            return false;
        }
        nr4 nr4Var = (nr4) obj;
        if (Objects.equals(this.a, nr4Var.a) && Objects.equals(this.b, nr4Var.b) && Objects.equals(this.c, nr4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
