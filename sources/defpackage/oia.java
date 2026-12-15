package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class oia {
    public static final oia b = new oia(new HashSet());
    public static final String c;
    public final lv5 a;

    static {
        String str = pmc.a;
        c = "0";
    }

    public oia(HashSet hashSet) {
        this.a = lv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oia)) {
            return false;
        }
        return this.a.equals(((oia) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
