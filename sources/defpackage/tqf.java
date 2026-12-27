package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class tqf implements Serializable {
    public final Object a;

    public tqf(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tqf) {
            return ddh.a(this.a, ((tqf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return qz6.n("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
