package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class vba {
    public static final vba b = new vba(new HashSet());
    public static final String c;
    public final aq5 a;

    static {
        String str = xec.a;
        c = "0";
    }

    public vba(HashSet hashSet) {
        this.a = aq5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vba)) {
            return false;
        }
        return this.a.equals(((vba) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
