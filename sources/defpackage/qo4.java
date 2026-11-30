package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qo4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo4)) {
            return false;
        }
        qo4 qo4Var = (qo4) obj;
        if (Objects.equals(this.a, qo4Var.a) && Objects.equals(this.b, qo4Var.b) && Objects.equals(this.c, qo4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
