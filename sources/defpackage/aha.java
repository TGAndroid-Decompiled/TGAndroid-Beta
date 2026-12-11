package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class aha {
    public static final aha b = new aha(new HashSet());
    public static final String c;
    public final nu5 a;

    static {
        String str = nkc.a;
        c = "0";
    }

    public aha(HashSet hashSet) {
        this.a = nu5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aha)) {
            return false;
        }
        return this.a.equals(((aha) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
