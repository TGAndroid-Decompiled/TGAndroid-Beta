package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class nqa {
    public static final nqa b = new nqa(new HashSet());
    public static final String c;
    public final g06 a;

    static {
        String str = ovc.a;
        c = "0";
    }

    public nqa(HashSet hashSet) {
        this.a = g06.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nqa)) {
            return false;
        }
        return this.a.equals(((nqa) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
