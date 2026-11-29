package defpackage;

import java.util.Collections;
import java.util.List;
public final class a5c {
    public static final String c;
    public static final String d;
    public final u4c a;
    public final kq5 b;

    static {
        String str = ifc.a;
        c = "0";
        d = "1";
    }

    public a5c(u4c u4cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= u4cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = u4cVar;
        this.b = kq5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a5c.class == obj.getClass()) {
            a5c a5cVar = (a5c) obj;
            if (this.a.equals(a5cVar.a) && this.b.equals(a5cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public a5c(u4c u4cVar, int i) {
        this(u4cVar, kq5.u(Integer.valueOf(i)));
    }
}
