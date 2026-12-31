package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class ksg implements Serializable {
    public final Object a;

    public ksg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ksg) {
            return kgi.a(this.a, ((ksg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zo6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
