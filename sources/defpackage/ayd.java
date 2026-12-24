package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class ayd implements Serializable {
    public final Object a;

    public ayd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ayd) {
            return qjf.a(this.a, ((ayd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ho4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
