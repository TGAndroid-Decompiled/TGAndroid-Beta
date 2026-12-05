package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class vrd implements Serializable {
    public final Object a;

    public vrd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vrd) {
            return ldf.a(this.a, ((vrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return wx6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
