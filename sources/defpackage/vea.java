package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class vea {
    public static final vea b = new vea(new HashSet());
    public static final String c;
    public final vs5 a;

    static {
        String str = hic.a;
        c = "0";
    }

    public vea(HashSet hashSet) {
        this.a = vs5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vea)) {
            return false;
        }
        return this.a.equals(((vea) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
