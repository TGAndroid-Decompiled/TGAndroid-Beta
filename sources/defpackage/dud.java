package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class dud implements Serializable {
    public final Object a;

    public dud(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dud) {
            return yff.a(this.a, ((dud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return go4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
