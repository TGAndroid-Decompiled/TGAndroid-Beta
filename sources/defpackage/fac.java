package defpackage;

import java.util.Collections;
import java.util.List;
public final class fac {
    public static final String c;
    public static final String d;
    public final z9c a;
    public final bu5 b;

    static {
        String str = nkc.a;
        c = "0";
        d = "1";
    }

    public fac(z9c z9cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= z9cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = z9cVar;
        this.b = bu5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fac.class == obj.getClass()) {
            fac facVar = (fac) obj;
            if (this.a.equals(facVar.a) && this.b.equals(facVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public fac(z9c z9cVar, int i) {
        this(z9cVar, bu5.u(Integer.valueOf(i)));
    }
}
