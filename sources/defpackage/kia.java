package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class kia {
    public static final kia b = new kia(new HashSet());
    public static final String c;
    public final iv5 a;

    static {
        String str = gmc.a;
        c = "0";
    }

    public kia(HashSet hashSet) {
        this.a = iv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kia)) {
            return false;
        }
        return this.a.equals(((kia) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
