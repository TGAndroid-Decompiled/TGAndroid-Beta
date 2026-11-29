package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class vmd implements Serializable {
    public final Object a;

    public vmd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vmd) {
            return i8f.a(this.a, ((vmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return te4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
