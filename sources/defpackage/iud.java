package defpackage;

import java.io.Serializable;
public final class iud extends ktd implements Serializable {
    public final ktd a;

    public iud(ktd ktdVar) {
        this.a = ktdVar;
    }

    @Override
    public final ktd a() {
        return this.a;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iud) {
            return this.a.equals(((iud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
