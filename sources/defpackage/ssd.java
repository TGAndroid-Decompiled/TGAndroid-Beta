package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class ssd implements Serializable {
    public final Object a;

    public ssd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ssd) {
            return mef.a(this.a, ((ssd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return bh4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
