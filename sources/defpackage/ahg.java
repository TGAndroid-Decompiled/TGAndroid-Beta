package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class ahg implements Serializable {
    public final Object a;

    public ahg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ahg) {
            return w3i.a(this.a, ((ahg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ss6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
