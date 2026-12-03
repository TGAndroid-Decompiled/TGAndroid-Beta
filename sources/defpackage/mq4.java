package defpackage;

import j$.util.Objects;
import java.util.List;
public final class mq4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq4)) {
            return false;
        }
        mq4 mq4Var = (mq4) obj;
        if (Objects.equals(this.a, mq4Var.a) && Objects.equals(this.b, mq4Var.b) && Objects.equals(this.c, mq4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
