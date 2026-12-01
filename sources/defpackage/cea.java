package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class cea {
    public static final cea b = new cea(new HashSet());
    public static final String c;
    public final as5 a;

    static {
        String str = ghc.a;
        c = "0";
    }

    public cea(HashSet hashSet) {
        this.a = as5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cea)) {
            return false;
        }
        return this.a.equals(((cea) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
