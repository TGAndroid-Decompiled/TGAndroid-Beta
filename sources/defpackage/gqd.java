package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class gqd implements Serializable {
    public final Object a;

    public gqd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gqd) {
            return vbf.a(this.a, ((gqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jg4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
