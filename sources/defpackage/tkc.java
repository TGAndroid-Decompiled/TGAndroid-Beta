package defpackage;

import java.util.Collections;
import java.util.List;
public final class tkc {
    public static final String c;
    public static final String d;
    public final nkc a;
    public final uz5 b;

    static {
        String str = ovc.a;
        c = "0";
        d = "1";
    }

    public tkc(nkc nkcVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= nkcVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = nkcVar;
        this.b = uz5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tkc.class == obj.getClass()) {
            tkc tkcVar = (tkc) obj;
            if (this.a.equals(tkcVar.a) && this.b.equals(tkcVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public tkc(nkc nkcVar, int i) {
        this(nkcVar, uz5.u(Integer.valueOf(i)));
    }
}
