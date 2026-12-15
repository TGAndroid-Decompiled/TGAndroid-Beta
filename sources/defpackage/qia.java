package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class qia {
    public static final qia b = new qia(new HashSet());
    public static final String c;
    public final nv5 a;

    static {
        String str = smc.a;
        c = "0";
    }

    public qia(HashSet hashSet) {
        this.a = nv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qia)) {
            return false;
        }
        return this.a.equals(((qia) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
