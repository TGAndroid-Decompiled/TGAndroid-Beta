package defpackage;

import java.util.Collections;
import java.util.List;
public final class cxe {
    public static final String c;
    public static final String d;
    public final wwe a;
    public final dv5 b;

    static {
        String str = t7f.a;
        c = "0";
        d = "1";
    }

    public cxe(wwe wweVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= wweVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = wweVar;
        this.b = dv5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cxe.class == obj.getClass()) {
            cxe cxeVar = (cxe) obj;
            if (this.a.equals(cxeVar.a) && this.b.equals(cxeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public cxe(wwe wweVar, int i) {
        this(wweVar, dv5.u(Integer.valueOf(i)));
    }
}
