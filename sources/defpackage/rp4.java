package defpackage;

import j$.util.Objects;
import java.util.List;
public final class rp4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp4)) {
            return false;
        }
        rp4 rp4Var = (rp4) obj;
        if (Objects.equals(this.a, rp4Var.a) && Objects.equals(this.b, rp4Var.b) && Objects.equals(this.c, rp4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
