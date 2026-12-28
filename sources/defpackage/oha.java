package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class oha {
    public static final oha b = new oha(new HashSet());
    public static final String c;
    public final pv5 a;

    static {
        String str = t7f.a;
        c = "0";
    }

    public oha(HashSet hashSet) {
        this.a = pv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oha)) {
            return false;
        }
        return this.a.equals(((oha) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
