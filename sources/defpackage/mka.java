package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class mka {
    public static final mka b = new mka(new HashSet());
    public static final String c;
    public final xv5 a;

    static {
        String str = spc.a;
        c = "0";
    }

    public mka(HashSet hashSet) {
        this.a = xv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mka)) {
            return false;
        }
        return this.a.equals(((mka) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
