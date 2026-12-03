package defpackage;

import j$.util.Objects;
import java.util.List;
public final class kq4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq4)) {
            return false;
        }
        kq4 kq4Var = (kq4) obj;
        if (Objects.equals(this.a, kq4Var.a) && Objects.equals(this.b, kq4Var.b) && Objects.equals(this.c, kq4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
