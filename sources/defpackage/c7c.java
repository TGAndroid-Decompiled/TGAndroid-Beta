package defpackage;

import java.util.Collections;
import java.util.List;
public final class c7c {
    public static final String c;
    public static final String d;
    public final w6c a;
    public final pr5 b;

    static {
        String str = jhc.a;
        c = "0";
        d = "1";
    }

    public c7c(w6c w6cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= w6cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = w6cVar;
        this.b = pr5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c7c.class == obj.getClass()) {
            c7c c7cVar = (c7c) obj;
            if (this.a.equals(c7cVar.a) && this.b.equals(c7cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public c7c(w6c w6cVar, int i) {
        this(w6cVar, pr5.u(Integer.valueOf(i)));
    }
}
