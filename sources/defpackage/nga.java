package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class nga {
    public static final nga b = new nga(new HashSet());
    public static final String c;
    public final kt5 a;

    static {
        String str = dkc.a;
        c = "0";
    }

    public nga(HashSet hashSet) {
        this.a = kt5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nga)) {
            return false;
        }
        return this.a.equals(((nga) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
