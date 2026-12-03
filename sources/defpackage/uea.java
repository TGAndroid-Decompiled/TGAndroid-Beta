package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class uea {
    public static final uea b = new uea(new HashSet());
    public static final String c;
    public final us5 a;

    static {
        String str = gic.a;
        c = "0";
    }

    public uea(HashSet hashSet) {
        this.a = us5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uea)) {
            return false;
        }
        return this.a.equals(((uea) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
