package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class ija {
    public static final ija b = new ija(new HashSet());
    public static final String c;
    public final rv5 a;

    static {
        String str = lbf.a;
        c = "0";
    }

    public ija(HashSet hashSet) {
        this.a = rv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ija)) {
            return false;
        }
        return this.a.equals(((ija) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
