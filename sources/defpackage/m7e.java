package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class m7e implements Serializable {
    public final Object a;

    public m7e(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m7e) {
            return stf.a(this.a, ((m7e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return yz6.m("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
