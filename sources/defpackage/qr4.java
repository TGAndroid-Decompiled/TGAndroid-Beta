package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qr4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr4)) {
            return false;
        }
        qr4 qr4Var = (qr4) obj;
        if (Objects.equals(this.a, qr4Var.a) && Objects.equals(this.b, qr4Var.b) && Objects.equals(this.c, qr4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
