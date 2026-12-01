package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class cpd implements Serializable {
    public final Object a;

    public cpd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cpd) {
            return raf.a(this.a, ((cpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return rw6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
