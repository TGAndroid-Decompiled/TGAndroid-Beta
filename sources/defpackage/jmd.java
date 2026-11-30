package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class jmd implements Serializable {
    public final Object a;

    public jmd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jmd) {
            return w7f.a(this.a, ((jmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return me4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
