package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class iha {
    public static final iha b = new iha(new HashSet());
    public static final String c;
    public final ou5 a;

    static {
        String str = wkc.a;
        c = "0";
    }

    public iha(HashSet hashSet) {
        this.a = ou5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iha)) {
            return false;
        }
        return this.a.equals(((iha) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
