package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class bod implements Serializable {
    public final Object a;

    public bod(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bod) {
            return r9f.a(this.a, ((bod) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return uv6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
