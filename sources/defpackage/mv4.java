package defpackage;

import j$.util.Objects;
import java.util.List;
public final class mv4 {
    public String a;
    public String b;
    public List c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv4)) {
            return false;
        }
        mv4 mv4Var = (mv4) obj;
        if (Objects.equals(this.a, mv4Var.a) && Objects.equals(this.b, mv4Var.b) && Objects.equals(this.c, mv4Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
