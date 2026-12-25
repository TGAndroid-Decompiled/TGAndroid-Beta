package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class era {
    public static final era b = new era(new HashSet());
    public static final String c;
    public final j16 a;

    static {
        String str = swc.a;
        c = "0";
    }

    public era(HashSet hashSet) {
        this.a = j16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof era)) {
            return false;
        }
        return this.a.equals(((era) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
