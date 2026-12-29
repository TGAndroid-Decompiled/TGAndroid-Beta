package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class ukg implements Serializable {
    public final Object a;

    public ukg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ukg) {
            return n7i.a(this.a, ((ukg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zt6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
