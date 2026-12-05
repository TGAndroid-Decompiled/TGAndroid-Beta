package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class cga {
    public static final cga b = new cga(new HashSet());
    public static final String c;
    public final dt5 a;

    static {
        String str = wjc.a;
        c = "0";
    }

    public cga(HashSet hashSet) {
        this.a = dt5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cga)) {
            return false;
        }
        return this.a.equals(((cga) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
