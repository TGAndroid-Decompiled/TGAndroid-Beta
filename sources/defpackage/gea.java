package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class gea {
    public static final gea b = new gea(new HashSet());
    public static final String c;
    public final as5 a;

    static {
        String str = mhc.a;
        c = "0";
    }

    public gea(HashSet hashSet) {
        this.a = as5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gea)) {
            return false;
        }
        return this.a.equals(((gea) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
