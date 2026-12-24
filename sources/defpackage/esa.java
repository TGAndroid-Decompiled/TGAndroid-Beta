package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class esa {
    public static final esa b = new esa(new HashSet());
    public static final String c;
    public final n16 a;

    static {
        String str = ayc.a;
        c = "0";
    }

    public esa(HashSet hashSet) {
        this.a = n16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esa)) {
            return false;
        }
        return this.a.equals(((esa) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
