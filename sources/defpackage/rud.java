package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class rud implements Serializable {
    public final Object a;

    public rud(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rud) {
            return mgf.a(this.a, ((rud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jo4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
