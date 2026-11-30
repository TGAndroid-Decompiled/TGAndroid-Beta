package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class bda {
    public static final bda b = new bda(new HashSet());
    public static final String c;
    public final er5 a;

    static {
        String str = egc.a;
        c = "0";
    }

    public bda(HashSet hashSet) {
        this.a = er5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bda)) {
            return false;
        }
        return this.a.equals(((bda) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
