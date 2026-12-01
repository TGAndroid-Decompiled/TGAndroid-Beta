package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class fea {
    public static final fea b = new fea(new HashSet());
    public static final String c;
    public final bs5 a;

    static {
        String str = jhc.a;
        c = "0";
    }

    public fea(HashSet hashSet) {
        this.a = bs5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fea)) {
            return false;
        }
        return this.a.equals(((fea) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
