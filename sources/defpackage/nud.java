package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class nud implements Serializable {
    public final Object a;

    public nud(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nud) {
            return igf.a(this.a, ((nud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return io4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
