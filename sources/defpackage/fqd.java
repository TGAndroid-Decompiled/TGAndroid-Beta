package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class fqd implements Serializable {
    public final Object a;

    public fqd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fqd) {
            return ubf.a(this.a, ((fqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ig4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
