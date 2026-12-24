package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qw4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw4)) {
            return false;
        }
        qw4 qw4Var = (qw4) obj;
        if (Objects.equals(this.a, qw4Var.a) && Objects.equals(this.b, qw4Var.b) && Objects.equals(this.c, qw4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
